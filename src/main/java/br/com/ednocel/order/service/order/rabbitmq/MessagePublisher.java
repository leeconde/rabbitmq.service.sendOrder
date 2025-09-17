package br.com.ednocel.order.service.order.rabbitmq;

import br.com.ednocel.order.service.order.config.RabbitMQConfig;
import br.com.ednocel.order.service.order.domain.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessagePublisher {

    private final RabbitTemplate rabbitTemplate;

    public MessagePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(Order order) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                order
        );

        System.out.println("Mensagem enviada com sucesso.");
    }
}
