package com.saga_orchestrator_service.service;

import com.saga_orchestrator_service.dto.Order;
import com.saga_orchestrator_service.dto.OrderRequest;
import com.saga_orchestrator_service.feign.InventoryFeignClinet;
import com.saga_orchestrator_service.feign.OrderFeignClient;
import com.saga_orchestrator_service.feign.PaymentFeignClient;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;



@Service
public class SagaService {
    private static final Logger log = LoggerFactory.getLogger(SagaService.class);

    private final OrderFeignClient orderFeignClient;
    private final InventoryFeignClinet inventoryFeignClinet;
    private final PaymentFeignClient paymentFeignClient;

    public SagaService(OrderFeignClient orderFeignClient, InventoryFeignClinet inventoryFeignClinet, PaymentFeignClient paymentFeignClient) {
        this.orderFeignClient = orderFeignClient;
        this.inventoryFeignClinet = inventoryFeignClinet;
        this.paymentFeignClient = paymentFeignClient;
    }
    public String executeSaga(OrderRequest request){
        Order order=null;
        try{
            log.info("STEP-1 -> CREATE ORDER");
            order=orderFeignClient.createOrder(request);
            log.info("ORDER CREATED :{}",order.getId());

            log.info("STEP 2 -> RESERVE INVENTORY");
            inventoryFeignClinet.reserveInventory(request);
            log.info("INVENTORY RESERVED");


            log.info("STEP 3 -> PROCESS PAYMENT");
            paymentFeignClient.makePayment(order);
            log.info("PAYMENT SUCCESS");

            log.info("STEP 4 -> CONFIRM ORDER");
            orderFeignClient.updateStatus(order.getId(),"CONFIRMED");
            log.info("ORDER CONFIRMED");
            return "ORDER CONFIRMED";

        } catch (Exception ex) {
            log.error("SAGA FAILED:{}",ex.getMessage());

            // COMPENSATING TRANSLATION
            try {
                log.info("COMPENSATION -> RELEASE INVENTORY");

                inventoryFeignClinet.releaseInventory(request);
                log.info("INVENTORY RELEASED");
            } catch (Exception e) {
                log.error("FAILED TO RELEASE INVENTORY");
            }

            try {
                if (order !=null){
                    log.info("COMPENSATION -> CANCEL ORDER");
                    orderFeignClient.updateStatus(order.getId(),"CANCELLED");
                    log.info("ORDER CANCELLED");
                }
            } catch (Exception e) {
                log.error("FAILED TO CANCEL ORDER");
            }
            return "PAYMENT FAILED -> INVENTORY RELEASED";
        }

    }
}
