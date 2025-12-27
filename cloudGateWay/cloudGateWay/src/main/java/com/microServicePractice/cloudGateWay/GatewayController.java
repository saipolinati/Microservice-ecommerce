package com.microServicePractice.cloudGateWay;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayController {

    @GetMapping("/orderServiceFallBack")
    public String orderServiceFallBack(){
        return "Order service is down !";
    }

    @GetMapping("/productServiceFallBack")
    public String productServiceFallBack(){
        return "Product service is down !";
    }

    @GetMapping("/paymentServiceFallBack")
    public String paymentServiceFallBack(){
        return "Payment service is down !";
    }
}
