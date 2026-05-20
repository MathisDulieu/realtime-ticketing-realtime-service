package com.mathisdulieu.ticketing.realtime.config;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import java.util.List;

import static org.springframework.util.Assert.hasText;
import static org.springframework.util.Assert.notEmpty;

@ConfigurationProperties(prefix = "realtime.kafka")
public record KafkaProperties(
        List<String> topics,
        String groupId
) implements InitializingBean {
    @Override
    public void afterPropertiesSet() {
        hasText(groupId, "realtime.kafka.groupId must be given");
        notEmpty(topics, "realtime.kafka.topics must not be null or empty");
        topics.forEach(topic -> hasText(topic, "Each topic in realtime.kafka.topics must be a non-blank string"));
    }
}