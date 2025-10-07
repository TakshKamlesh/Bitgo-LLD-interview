package com.bitgoinDataGenerator.gen.service;

import com.bitgoinDataGenerator.gen.entities.BitCoin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class KafkaService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public boolean updateLocation(String location){

        Random random = new Random();
        while(true) {
            BitCoin bitCoin = new BitCoin(random.nextInt(150));
            System.out.println("bitcoin generated with price : " + bitCoin.getCurrentPrice());
            kafkaTemplate.send("bitcoinDataTopic", String.valueOf(bitCoin.getCurrentPrice()));
        }
        return true;
    }
}
