package com.divyanshu.springboot.controller;

import com.divyanshu.springboot.kafka.KafkaJsonProducer;
import com.divyanshu.springboot.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka/json")
public class JsonMessageController {
    private KafkaJsonProducer kafkaJsonProducer;
    public JsonMessageController(KafkaJsonProducer kafkaJsonProducer) {
        this.kafkaJsonProducer = kafkaJsonProducer;
    }
    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestBody User user){
        kafkaJsonProducer.sendMessage(user);
        return ResponseEntity.ok("JSON Message sent to Kafka Topic");
    }
}
