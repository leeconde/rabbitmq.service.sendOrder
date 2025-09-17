package br.com.ednocel.order.service.order.domain;

import lombok.Data;

@Data
public class Order {

    private Integer id;

    private String customerName;

    private String customerEmail;

    private Double price;
}
