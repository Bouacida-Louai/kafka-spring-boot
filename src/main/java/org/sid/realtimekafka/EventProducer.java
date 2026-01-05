package org.sid.realtimekafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendEvent(String message) {
        kafkaTemplate.send(KafkaTopicConfig.TOPIC_NAME, message);
    }
}
