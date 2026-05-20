package com.mathisdulieu.ticketing.realtime;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class RealtimeEventConsumer {

    private final RealtimeService realtimeService;

    @KafkaListener(
            topics = "#{@kafkaProvider.getTopics()}",
            groupId = "#{@kafkaProvider.getGroupId()}"
    )
    public void consume(final RealtimeEvent realtimeEvent, final Acknowledgment acknowledgment) {
        log.debug("Received Kafka event: eventId={}", realtimeEvent.eventId());

        realtimeService.doSomething(realtimeEvent);

        acknowledgment.acknowledge();
    }
}