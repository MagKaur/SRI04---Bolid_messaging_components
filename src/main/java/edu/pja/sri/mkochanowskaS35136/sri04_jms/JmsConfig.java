package edu.pja.sri.mkochanowskaS35136.sri04_jms;

import jakarta.jms.ConnectionFactory;
import jakarta.jms.Destination;
import jakarta.jms.Session;
import org.springframework.boot.jms.autoconfigure.DefaultJmsListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.config.JmsListenerContainerFactory;
import org.springframework.jms.support.converter.JacksonJsonMessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;
import org.springframework.jms.support.destination.DynamicDestinationResolver;

@Configuration
@EnableJms
public class JmsConfig {

    public static final String TOPIC_ANALYZER = "ANALYZER.TOPIC";
    public static final String TOPIC_RACE_HISTORY = "RACE_HISTORY.TOPIC";

    public static final String QUEUE_MECHANIC = "MECHANIC.QUEUE";
    public static final String QUEUE_DRIVER = "DRIVER.QUEUE";
    public static final String QUEUE_PIT_REQUEST = "PIT_REQUEST.QUEUE";

    @Bean
    public JmsListenerContainerFactory<?> queueConnectionFactory(
            ConnectionFactory connectionFactory,
            DefaultJmsListenerContainerFactoryConfigurer configurer) {

        DefaultJmsListenerContainerFactory factory =
                new DefaultJmsListenerContainerFactory();

        configurer.configure(factory, connectionFactory);
        factory.setPubSubDomain(false);

        return factory;
    }

    @Bean
    public JmsListenerContainerFactory<?> topicConnectionFactory(
            ConnectionFactory connectionFactory,
            DefaultJmsListenerContainerFactoryConfigurer configurer) {

        DefaultJmsListenerContainerFactory factory =
                new DefaultJmsListenerContainerFactory();

        configurer.configure(factory, connectionFactory);
        factory.setPubSubDomain(true);

        return factory;
    }

    @Bean
    public DynamicDestinationResolver destinationResolver() {
        return new DynamicDestinationResolver() {
            @Override
            public Destination resolveDestinationName(Session session, String destinationName, boolean pubSubDomain) throws jakarta.jms.JMSException {

                if (destinationName.endsWith(".TOPIC")) {
                    pubSubDomain = true;
                }

                return super.resolveDestinationName(session, destinationName, pubSubDomain);
            }
        };
    }

    @Bean
    public MessageConverter messageConverter() {

        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();

        converter.setTargetType(MessageType.TEXT);
        converter.setTypeIdPropertyName("_type");

        return converter;
    }
}