package com.jamarlesf.plazoletanotifications.infrastructure.out.sns;

import com.jamarlesf.plazoletanotifications.domain.spi.SmsPort;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;

public class SnsAdapter implements SmsPort {

    private final SnsClient snsClient;

    public SnsAdapter() {
        this.snsClient = SnsClient.builder()
                .region(Region.US_EAST_1)
                .credentialsProvider(DefaultCredentialsProvider.create())
                .build();
    }

    @Override
    public void sendSms(String phoneNumber, String message) {
        PublishRequest publishRequest = PublishRequest.builder()
                .message(message)
                .phoneNumber(phoneNumber)
                .build();

        snsClient.publish(publishRequest);
    }
}
