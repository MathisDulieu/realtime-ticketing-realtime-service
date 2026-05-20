package com.mathisdulieu.ticketing.realtime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.support.Acknowledgment;

@ExtendWith(MockitoExtension.class)
class RealtimeEventConsumerTest {

    @Mock
    private RealtimeService realtimeService;
    @Mock
    private Acknowledgment acknowledgment;
    @InjectMocks
    private RealtimeEventConsumer realtimeEventConsumer;

    @Test
    void shouldConsumeAndProcessRealtimeEvent() {
        // Arrange
        RealtimeEvent realtimeEvent = RealtimeEvent.builder()
                .eventId("event-id")
                .build();

        // Act
        realtimeEventConsumer.consume(realtimeEvent, acknowledgment);

        // Assert
        InOrder inOrder = Mockito.inOrder(realtimeService, acknowledgment);
        inOrder.verify(realtimeService).doSomething(realtimeEvent);
        inOrder.verify(acknowledgment).acknowledge();
        inOrder.verifyNoMoreInteractions();
    }

}