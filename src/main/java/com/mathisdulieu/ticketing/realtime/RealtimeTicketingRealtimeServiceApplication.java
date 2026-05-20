package com.mathisdulieu.ticketing.realtime;

import com.mathisdulieu.ticketing.realtime.config.KafkaProperties;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Date;
import java.util.TimeZone;

@Slf4j
@SpringBootApplication
@ComponentScan(basePackages = {"com.mathisdulieu.ticketing.realtime"})
@EnableConfigurationProperties({
        KafkaProperties.class
})
public class RealtimeTicketingRealtimeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RealtimeTicketingRealtimeServiceApplication.class, args);
    }

    @PostConstruct
    void steUtcTimeZone() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        log.info("RealtimeTicketingRealtimeServiceApplication running in UTC timezone at : {}", new Date());
    }

    @Configuration
    @Profile("test")
    @ComponentScan(lazyInit = true)
    static class ConfigForShorterBootTimeForTests {
    }
}