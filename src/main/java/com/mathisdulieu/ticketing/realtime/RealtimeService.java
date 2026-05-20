package com.mathisdulieu.ticketing.realtime;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RealtimeService {

    public void doSomething(RealtimeEvent realtimeEvent) {
        log.info("I did something with eventId: {} ", realtimeEvent.eventId());
    }

}
