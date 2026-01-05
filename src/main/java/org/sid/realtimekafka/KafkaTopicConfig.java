package org.sid.realtimekafka;


import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    public static final String TOPIC_NAME = "realtime-events";

    @Bean
    public NewTopic realtimeEventsTopic() {
        return new NewTopic(
                TOPIC_NAME,
                1,      // partitions
                (short) 1 // replication factor
        );
    }

}
