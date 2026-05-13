package edu.pja.sri.mkochanowskaS35136.sri04_jms;


import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.AlertMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class BolidDriverReceiver {

    private static final Logger LOG =
            LoggerFactory.getLogger(BolidDriverReceiver.class);

    @JmsListener(
            destination = JmsConfig.QUEUE_DRIVER,
            containerFactory = "queueConnectionFactory"
    )
    public void receiveDriverAlert(AlertMessage alert) {

        LOG.info("KIEROWCA otrzymał alert: {}", alert);
    }
}
