package com.divyanshu.springboot.kafka;

import com.divyanshu.springboot.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaJsonConsumer {
    @Value("${spring.kafka.topic.json-name}")
    private String jsonTopicName;
    private static final Logger logger = LoggerFactory.getLogger(KafkaJsonConsumer.class);

    @KafkaListener(topics = "${spring.kafka.topic.json-name}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(User user){
        logger.info(String.format("JSON Message received -> %s", user.toString()));
    }

}
