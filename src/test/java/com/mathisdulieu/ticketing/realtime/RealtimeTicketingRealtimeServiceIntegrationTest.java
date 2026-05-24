package com.mathisdulieu.ticketing.realtime;

import com.mathisdulieu.ticketing.library.test.kafka.consumer.GenericTestKafkaConsumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.context.annotation.Import;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EmbeddedKafka(partitions = 1, topics = {"test-topic-1"})
@ActiveProfiles("test")
@Import({
    RealtimeTicketingRealtimeServiceConfigurationTests.class,
    RealtimeTicketingRealtimeServiceIntegrationTest.TestKafkaConsumer.class
})
class RealtimeTicketingRealtimeServiceIntegrationTest {

    @Autowired
    private KafkaTemplate<String, RealtimeEvent> kafkaTemplate;

    @Autowired
    private TestKafkaConsumer testKafkaConsumer;

    @Test
    void shouldDoSomething_whenRealtimeEventIsReceived() throws InterruptedException {
        // Arrange
        RealtimeEvent realtimeEvent = RealtimeEvent.builder()
                .eventId("event-id")
                .build();

        // Act
        kafkaTemplate.send("test-topic-1", "key", realtimeEvent);

        // Assert
        ConsumerRecord<String, RealtimeEvent> record = testKafkaConsumer.consumer.pollRecord("test-topic-1", 5);
        assertThat(record.value()).isEqualTo(realtimeEvent);
        assertThat(record.topic()).isEqualTo("test-topic-1");
        assertThat(record.key()).isEqualTo("key");
    }

    @TestComponent
    static class TestKafkaConsumer {
        final GenericTestKafkaConsumer<RealtimeEvent> consumer = new GenericTestKafkaConsumer<>();

        @KafkaListener(
            topics = {"test-topic-1"},
            groupId = "test-group",
            containerFactory = "realtimeEventKafkaListenerContainerFactory"
        )
        public void consume(ConsumerRecord<String, RealtimeEvent> record) {
            consumer.records.add(record);
        }
    }

}
