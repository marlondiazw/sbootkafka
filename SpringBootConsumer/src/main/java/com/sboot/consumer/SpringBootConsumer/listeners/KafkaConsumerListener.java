package com.sboot.consumer.SpringBootConsumer.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConsumerListener {

    private Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerListener.class);

    @KafkaListener(topics = {"viajes"}, groupId = "my-group-id1")
    public void listener (String message) {
        LOGGER.info("Message received: "+ message);
    }
}
