package edu.pja.sri.mkochanowskaS35136.sri04_jms;


import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.PitRequestMessage;
import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.PitResponseMessage;
import jakarta.jms.Destination;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class BossReceiver {

    private final JmsTemplate jmsTemplate;

    private final Random random = new Random();

    private static final Logger LOG =
            LoggerFactory.getLogger(BossReceiver.class);

    @JmsListener(
            destination = JmsConfig.QUEUE_PIT_REQUEST,
            containerFactory = "queueConnectionFactory"
    )
    public void receivePitRequest(
            @Payload PitRequestMessage request,
            @Headers org.springframework.messaging.MessageHeaders headers,
            Message message
    ) throws JMSException {

        LOG.info("Boss otrzymał prośbę: {}", request);

        boolean accepted = random.nextBoolean();

        PitResponseMessage response = PitResponseMessage.builder()
                .requestId(request.getId())
                .accepted(accepted)
                .message(
                        accepted
                                ? "Pit-stop zaakceptowany"
                                : "Pit-stop odrzucony"
                )
                .build();

        Destination replyTo = message.getJMSReplyTo();

        jmsTemplate.convertAndSend(replyTo, response);

        LOG.info("Boss wysłał odpowiedź: {}", response);
    }
}
