package com.harsh.billingservicems.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("/billing-api")
public class BillController {

    @GetMapping("/{name}")
    public String billingService(@PathVariable String name){

        double billamount = new Random().nextDouble(20000);

        return name + "Your bill amount is " + billamount;

    }

}
