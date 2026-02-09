package com.lms.learning_navigator.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class HiddenFeatureController {

    @GetMapping("/hidden-feature/{number}")
    public String getFact(@PathVariable int number) {
        RestTemplate rt = new RestTemplate();
        return rt.getForObject("http://numbersapi.com/" + number, String.class);
    }
}
