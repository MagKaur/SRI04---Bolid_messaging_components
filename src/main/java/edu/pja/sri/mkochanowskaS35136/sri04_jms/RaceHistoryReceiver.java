package edu.pja.sri.mkochanowskaS35136.sri04_jms;



import edu.pja.sri.mkochanowskaS35136.sri04_jms.model.CarStatusMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class RaceHistoryReceiver {

    private static final Logger LOG =
            LoggerFactory.getLogger(RaceHistoryReceiver.class);

    @JmsListener(
            destination = JmsConfig.TOPIC_RACE_HISTORY,
            containerFactory = "topicConnectionFactory"
    )
    public void saveRaceHistory(CarStatusMessage message) {

        LOG.info(
                "Historia wyścigu -> czas={}, tempSilnika={}, cisnienieOpon={}, cisnienieOleju={}, predkosc={}",
                message.getCreatedAt(),
                message.getEngineTemperature(),
                message.getTirePressure(),
                message.getOilPressure(),
                message.getSpeed()
        );
    }
}
