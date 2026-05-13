package edu.pja.sri.mkochanowskaS35136.sri04_jms;


import edu.pja.sri.mkochanowskaS35136.sri04_jms.JmsConfig;
import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.CarStatusMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class BolidSender {

    private final JmsTemplate jmsTemplate;

    private final Random random = new Random();

    private static final Logger LOG =
            LoggerFactory.getLogger(BolidSender.class);

    @Scheduled(fixedRate = 10000)
    public void sendCarStatus() {

        CarStatusMessage message = CarStatusMessage.builder()
                .id(CarStatusMessage.nextId())
                .createdAt(LocalDateTime.now())
                .engineTemperature(80 + random.nextDouble() * 40)
                .tirePressure(1.5 + random.nextDouble() * 2)
                .oilPressure(2 + random.nextDouble() * 5)
                .speed(180 + random.nextInt(120))
                .build();

        jmsTemplate.convertAndSend(
                JmsConfig.TOPIC_ANALYZER,
                message
        );

        jmsTemplate.convertAndSend(
                JmsConfig.TOPIC_RACE_HISTORY,
                message
        );

        LOG.info("Bolid wysłał dane: {}", message);
    }
}
