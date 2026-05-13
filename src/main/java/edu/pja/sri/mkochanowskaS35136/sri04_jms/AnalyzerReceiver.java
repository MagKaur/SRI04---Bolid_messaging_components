package edu.pja.sri.mkochanowskaS35136.sri04_jms;

import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.AlertMessage;
import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.CarStatusMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AnalyzerReceiver {

    private final JmsTemplate jmsTemplate;

    private static final Logger LOG =
            LoggerFactory.getLogger(AnalyzerReceiver.class);

    @JmsListener(
            destination = JmsConfig.TOPIC_ANALYZER,
            containerFactory = "topicConnectionFactory"
    )
    public void analyze(CarStatusMessage message) {

        LOG.info("Analyzer analizuje dane: {}", message);

        if (message.getEngineTemperature() > 105) {

            AlertMessage alert = AlertMessage.builder()
                    .carStatusId(message.getId())
                    .alertType("TEMPERATURA_SILNIKA")
                    .message("Za wysoka temperatura silnika")
                    .seriousFailure(message.getEngineTemperature() > 115)
                    .build();

            routeAlert(alert);
        }

        if (message.getTirePressure() < 1.8) {

            AlertMessage alert = AlertMessage.builder()
                    .carStatusId(message.getId())
                    .alertType("CISNIENIE_OPON")
                    .message("Za niskie ciśnienie opon")
                    .seriousFailure(message.getTirePressure() < 1.6)
                    .build();

            routeAlert(alert);
        }

        if (message.getOilPressure() < 3.0) {

            AlertMessage alert = AlertMessage.builder()
                    .carStatusId(message.getId())
                    .alertType("CISNIENIE_OLEJU")
                    .message("Za niskie ciśnienie oleju")
                    .seriousFailure(message.getOilPressure() < 2.5)
                    .build();

            routeAlert(alert);
        }
    }

    private void routeAlert(AlertMessage alert) {

        jmsTemplate.convertAndSend(
                JmsConfig.QUEUE_MECHANIC,
                alert
        );

        LOG.info("Alert wysłany do mechanika: {}", alert);

        if (alert.isSeriousFailure()) {

            jmsTemplate.convertAndSend(
                    JmsConfig.QUEUE_DRIVER,
                    alert
            );

            LOG.info("Poważna awaria -> alert wysłany do kierowcy");
        }
    }
}
