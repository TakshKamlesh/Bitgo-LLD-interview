package com.cryptoApp.demo.service;

import com.cryptoApp.demo.entities.BitCoin;
import com.cryptoApp.demo.entities.Notification;
import com.cryptoApp.demo.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private NotificationRepository notificationRepository;

    private static final int THRESHHOLD_PRICE = 100;

    @KafkaListener(topics = "bitcoinDataTopic")
    public boolean listenBitcoinPrice(String price){

        if(Integer.valueOf(price) > THRESHHOLD_PRICE){
            String emailText = "Bitcoin price is " + Integer.valueOf(price) + " which is above the threshhold of " + THRESHHOLD_PRICE;
            Notification notification = new Notification(emailText);
            System.out.println(emailText);
            notificationRepository.save(notification);
        }
        return true;
    }

    public void getAllNotifications(){
        notificationRepository.findAll().forEach(System.out::println);
    }
}
