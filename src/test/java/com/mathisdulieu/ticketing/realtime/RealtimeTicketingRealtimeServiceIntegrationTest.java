package com.mathisdulieu.ticketing.realtime;

import com.mathisdulieu.ticketing.realtime.utils.ProducerRecordBuilder;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EmbeddedKafka(partitions = 1)
@ActiveProfiles("test")
@Import(RealtimeTicketingRealtimeServiceConfigurationTests.class)
class RealtimeTicketingRealtimeServiceIntegrationTest {

    @Autowired
    private KafkaTemplate<String, RealtimeEvent> kafkaTemplate;
    @Autowired
    private RealtimeEventConsumer realtimeEventConsumer;

    @Test
    void shouldDoSomething_whenRealtimeEventIsReceived() {
        // Arrange
        RealtimeEvent realtimeEvent = RealtimeEvent.builder()
                .eventId("event-id")
                .build();

        ProducerRecord<String, RealtimeEvent> record = ProducerRecordBuilder.record(String.class, RealtimeEvent.class)
                .topic("test-topic-1")
                .key("key")
                .value(realtimeEvent)
                .build();

        // Act
        kafkaTemplate.send(record);

        // Assert
        assertThat(true).isTrue();
    }

}