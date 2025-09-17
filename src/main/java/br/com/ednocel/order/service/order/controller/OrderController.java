package br.com.ednocel.order.service.order.controller;

import br.com.ednocel.order.service.order.domain.Order;
import br.com.ednocel.order.service.order.rabbitmq.MessagePublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final MessagePublisher publisher;

    public OrderController(MessagePublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    public ResponseEntity<String> sendOrder(@RequestBody Order order) {
        publisher.sendMessage(order);
        return ResponseEntity.ok("Pedido enviado com sucesso");
    }
}
