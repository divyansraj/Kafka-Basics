package com.divyanshu.springboot.kafka;

import com.divyanshu.springboot.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class KafkaJsonProducer {

    @Value("${spring.kafka.topic.json-name}")
    private String jsonTopicName;
    private static final Logger logger = LoggerFactory.getLogger(KafkaJsonProducer.class);

    private KafkaTemplate<String, User> kafkaTemplate;
    public KafkaJsonProducer(KafkaTemplate<String, User> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(User user){
        logger.info(String.format("Message sent -> %s",user.toString()));
        Message<User> message= MessageBuilder
                .withPayload(user)
                .setHeader(KafkaHeaders.TOPIC,jsonTopicName)
                .build();
        kafkaTemplate.send(message);
    }


}
