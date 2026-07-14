package com.jamarlesf.plazoletanotifications.infrastructure.configuration;

import com.jamarlesf.plazoletanotifications.domain.api.NotificationServicePort;
import com.jamarlesf.plazoletanotifications.domain.spi.SmsPort;
import com.jamarlesf.plazoletanotifications.domain.usecase.NotificationUseCase;
import com.jamarlesf.plazoletanotifications.infrastructure.out.sns.SnsAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public SmsPort smsPort() {
        return new SnsAdapter();
    }

    @Bean
    public NotificationServicePort notificationServicePort(SmsPort smsPort) {
        return new NotificationUseCase(smsPort);
    }
}
