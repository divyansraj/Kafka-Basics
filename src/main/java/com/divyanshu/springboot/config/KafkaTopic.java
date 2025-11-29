package com.divyanshu.springboot.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

@Configuration
public class KafkaTopic {
    @Value("${spring.kafka.topic.name}")
    private String topicName;
    @Value("${spring.kafka.topic.json-name}")
    private String jsonTopicName;
    @Bean
    public NewTopic createTopic(){
        return TopicBuilder.name(topicName)
                .partitions(3)
                .replicas(1)
                .build();
    }
    @Bean
    public KafkaAdmin.NewTopics additionalTopics() {
        return new KafkaAdmin.NewTopics(
                TopicBuilder.name(jsonTopicName)
                        .build(),
                TopicBuilder.name("defaultPart")
                        .replicas(1)
                        .build(),
                TopicBuilder.name("defaultRepl")
                        .partitions(3)
                        .build());
    }
}
