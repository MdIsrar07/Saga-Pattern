package com.saga_orchestrator_service.feign;

import com.saga_orchestrator_service.dto.Order;
import com.saga_orchestrator_service.dto.OrderRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "order-service")
public interface OrderFeignClient {



    @PostMapping("/orders")
    Order createOrder(@RequestBody OrderRequest request);

    @PutMapping("/orders/{id}/status")
    Order updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    );


}



