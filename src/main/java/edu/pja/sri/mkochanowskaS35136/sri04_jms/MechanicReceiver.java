package edu.pja.sri.mkochanowskaS35136.sri04_jms;



import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.AlertMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class MechanicReceiver {

    private static final Logger LOG =
            LoggerFactory.getLogger(MechanicReceiver.class);

    @JmsListener(
            destination = JmsConfig.QUEUE_MECHANIC,
            containerFactory = "queueConnectionFactory"
    )
    public void receiveAlert(AlertMessage alert) {

        LOG.info("MECHANIK otrzymał alert: {}", alert);
    }
}
