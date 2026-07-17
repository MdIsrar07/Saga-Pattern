package com.saga_orchestrator_service.controller;

import com.saga_orchestrator_service.dto.OrderRequest;
import com.saga_orchestrator_service.service.SagaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/saga")
public class SagaController {
    private final SagaService sagaService;

    public SagaController(SagaService sagaService) {
        this.sagaService = sagaService;
    }

    @PostMapping("/order")
    public String placeOrder(@RequestBody OrderRequest request){
        return sagaService.executeSaga(request);
    }
}
