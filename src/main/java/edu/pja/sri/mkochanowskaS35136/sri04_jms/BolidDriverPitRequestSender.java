package edu.pja.sri.mkochanowskaS35136.sri04_jms;


import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.PitRequestMessage;
import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.PitResponseMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class BolidDriverPitRequestSender {

    private final JmsTemplate jmsTemplate;

    private final JmsMessagingTemplate jmsMessagingTemplate;

    private static final Logger LOG =
            LoggerFactory.getLogger(BolidDriverPitRequestSender.class);

    @Scheduled(fixedRate = 30000)
    public void sendPitRequest() {

        PitRequestMessage request = PitRequestMessage.builder()
                .id(PitRequestMessage.nextId())
                .createdAt(LocalDateTime.now())
                .driverName("Max Verstappen")
                .reason("Potrzeba zmiany opon")
                .build();

        jmsMessagingTemplate.setJmsTemplate(jmsTemplate);

        LOG.info("Kierowca wysyła prośbę o pit-stop: {}", request);

        PitResponseMessage response =
                jmsMessagingTemplate.convertSendAndReceive(
                        JmsConfig.QUEUE_PIT_REQUEST,
                        request,
                        PitResponseMessage.class
                );

        LOG.info("Kierowca otrzymał odpowiedź: {}", response);
    }
}
