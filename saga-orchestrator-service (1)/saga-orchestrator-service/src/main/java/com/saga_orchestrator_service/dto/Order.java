package com.saga_orchestrator_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Order{
    private  long id;
    private String productCode;
    private Integer quantity;
    private Double amount;
    private String  status;

}
