package com.example.springbasic.IOCConfig;

import com.example.springbasic.service.TimeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public TimeService timeServiceBean() {
        return new TimeService();
    }
}
