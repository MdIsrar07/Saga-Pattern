package com.payment_service.controller;

import com.payment_service.dto.PaymentRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping()
    public ResponseEntity<String> makePayment(@RequestBody PaymentRequest request){
        boolean paymentSuccess=new Random().nextBoolean();

       if(paymentSuccess){
           return ResponseEntity.ok("PAYMENT SUCCESS");
       }
       return ResponseEntity.
               status(HttpStatus.BAD_REQUEST)
               .body("PAYMENT_FAILED");

    }

}
