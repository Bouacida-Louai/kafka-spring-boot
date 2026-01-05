package org.sid.realtimekafka;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventProducer eventProducer;

    @PostMapping
    public String publish(@RequestParam String message) {
        eventProducer.sendEvent(message);
        return "Message sent to Kafka";
    }
}
