package br.leetjourney.productultra.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String QUEUE_NAME = "product-creation-queue";

    @Bean
    public Queue queue() {
        // 'true' indica que a fila é durável (sobrevive ao reinício do RabbitMQ)
        return new Queue(QUEUE_NAME, true);
    }

    /**
     * Este Bean é essencial para converter seus DTOs em JSON automaticamente
     * antes de enviá-los para a fila do RabbitMQ.
     */
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}