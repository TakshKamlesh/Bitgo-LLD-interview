package com.cryptoApp.demo.controller;

import com.cryptoApp.demo.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private KafkaService kafkaService;

    @GetMapping("")
    public ResponseEntity<?> getAllNotifications(){
        kafkaService.getAllNotifications();
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }

}
