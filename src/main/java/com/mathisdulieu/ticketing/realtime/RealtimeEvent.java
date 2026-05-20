package com.mathisdulieu.ticketing.realtime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record RealtimeEvent(
        String eventId
) {
}