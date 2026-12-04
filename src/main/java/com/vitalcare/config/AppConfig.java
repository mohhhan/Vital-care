package com.vitalcare.config;

import java.time.Clock;
import java.time.ZoneId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ZoneId appZone(@Value("${vitalcare.zone:Asia/Kolkata}") String zone) {
        return ZoneId.of(zone);
    }

    @Bean
    public Clock clock(ZoneId appZone) {
        return Clock.system(appZone);
    }
}
