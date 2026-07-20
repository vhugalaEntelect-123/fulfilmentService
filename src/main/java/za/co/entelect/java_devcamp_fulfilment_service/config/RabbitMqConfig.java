package za.co.entelect.java_devcamp_fulfilment_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    public static final String FULFILMENT_EXCHANGE = "fulfilment.exchange";

    public static final String FULFILMENT_REQUEST_QUEUE = "fulfilment.request.queue";
    public static final String FULFILMENT_RESPONSE_QUEUE = "fulfilment.response.queue";
    public static final String FULFILMENT_DEAD_LETTER_QUEUE = "fulfilment.dead-letter.queue";

    public static final String FULFILMENT_REQUEST_ROUTING_KEY = "fulfilment.request";
    public static final String FULFILMENT_RESPONSE_ROUTING_KEY = "fulfilment.response";
    public static final String FULFILMENT_DEAD_LETTER_ROUTING_KEY = "fulfilment.dead-letter";

    @Bean
    public TopicExchange fulfilmentExchange() {
        return new TopicExchange(FULFILMENT_EXCHANGE);
    }

    @Bean
    public Queue fulfilmentRequestQueue() {
        return QueueBuilder
                .durable(FULFILMENT_REQUEST_QUEUE)
                .deadLetterExchange(FULFILMENT_EXCHANGE)
                .deadLetterRoutingKey(FULFILMENT_DEAD_LETTER_ROUTING_KEY)
                .build();
    }

    @Bean
    public Queue fulfilmentResponseQueue() {
        return QueueBuilder
                .durable(FULFILMENT_RESPONSE_QUEUE)
                .build();
    }

    @Bean
    public Queue fulfilmentDeadLetterQueue() {
        return QueueBuilder
                .durable(FULFILMENT_DEAD_LETTER_QUEUE)
                .build();
    }

    @Bean
    public Binding fulfilmentRequestBinding() {
        return BindingBuilder
                .bind(fulfilmentRequestQueue())
                .to(fulfilmentExchange())
                .with(FULFILMENT_REQUEST_ROUTING_KEY);
    }

    @Bean
    public Binding fulfilmentResponseBinding() {
        return BindingBuilder
                .bind(fulfilmentResponseQueue())
                .to(fulfilmentExchange())
                .with(FULFILMENT_RESPONSE_ROUTING_KEY);
    }

    @Bean
    public Binding fulfilmentDeadLetterBinding() {
        return BindingBuilder
                .bind(fulfilmentDeadLetterQueue())
                .to(fulfilmentExchange())
                .with(FULFILMENT_DEAD_LETTER_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(
            ConnectionFactory connectionFactory,
            MessageConverter jsonMessageConverter
    ) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter);
        return rabbitTemplate;
    }
}