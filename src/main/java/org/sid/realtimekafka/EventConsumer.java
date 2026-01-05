package org.sid.realtimekafka;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EventConsumer {

    @KafkaListener(
            topics = KafkaTopicConfig.TOPIC_NAME,
            groupId = "realtime-group"
    )
    public void consume(String message) {
        System.out.println("📥 Consumed message: " + message);
    }
}
