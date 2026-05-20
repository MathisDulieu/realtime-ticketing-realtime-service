package com.mathisdulieu.ticketing.realtime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatCode;

@ExtendWith(MockitoExtension.class)
class RealtimeServiceTest {

    @InjectMocks
    private RealtimeService realtimeService;

    @Test
    void shouldNotThrow_whenDoSomething() {
        // Arrange
        RealtimeEvent realtimeEvent = RealtimeEvent.builder()
                .eventId("event-id")
                .build();

        // Act & Assert
        assertThatCode(() -> realtimeService.doSomething(realtimeEvent))
                .doesNotThrowAnyException();
    }
}