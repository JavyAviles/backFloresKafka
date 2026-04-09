package com.edu.backend.str_consumer.listeners;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

@Log4j2 @Component
public class StrConsumerListener {

    @KafkaListener(groupId = "group-0", topics = "str-topic", containerFactory = "strContainerFactory")
    public void listener1(String message){
        log.info("Recibiendo un mensaje {}", message);
        log.info("Listener 1 ::: Recibiendo un mensaje {}", message);
    }
    @KafkaListener(groupId = "group-1", topics = "str-topic", containerFactory = "strContainerFactory")
    public void listener2(String message){
        log.info("Recibiendo un mensaje {}", message);
        log.info("Listener 1 ::: Recibiendo un mensaje {}", message);
    }
    @KafkaListener(groupId = "group-2", topics = "str-topic", containerFactory = "strContainerFactory")
    public void listener3(String message){
        log.info("Recibiendo un mensaje {}", message);
        log.info("Listener 1 ::: Recibiendo un mensaje {}", message);
    }
    @KafkaListener(groupId = "group-3", topics = "str-topic", containerFactory = "strContainerFactory")
    public void listener4(String message){
        log.info("Recibiendo un mensaje {}", message);
        log.info("Listener 1 ::: Recibiendo un mensaje {}", message);
    }
    @KafkaListener(groupId = "group-4", topics = "str-topic", containerFactory = "strContainerFactory")
    public void listener5(String message){
        log.info("Recibiendo un mensaje {}", message);
        log.info("Listener 1 ::: Recibiendo un mensaje {}", message);
    }
}
