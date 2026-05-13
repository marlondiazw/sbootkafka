package com.sboot.SpringBootKafka.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/travel")
public class TravelController {

    @GetMapping("/{id}")
    public String getTravel (@PathVariable String id) {
        return "Travel#:" + id;
    }
}
