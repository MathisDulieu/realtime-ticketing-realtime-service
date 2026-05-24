package com.mathisdulieu.ticketing.realtime;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RealtimeService {

    public void doSomething(final RealtimeEvent realtimeEvent) {
        log.info("I did something with eventId: {} ", realtimeEvent.eventId());
    }

}
