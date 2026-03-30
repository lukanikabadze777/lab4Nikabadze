/**
 * Project: Lab 4 - Pizza Messaging System
 * Purpose Details: Receives Pizza object as JSON using RabbitMQ
 * Course: IST 242, Section 001
 * Author: Luka Nikabadze
 * Date Developed: 2026-03-30
 * Last Date Changed: 2026-03-30
 * Rev: 1.0
 */
package com.lab4;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;

public class RabbitMQReceiver {

    private final static String QUEUE_NAME = "pizzaQueue";

    public static void main(String[] args) {
        try {
            ConnectionFactory factory = new ConnectionFactory();
            factory.setHost("localhost");

            Connection connection = factory.newConnection();
            Channel channel = connection.createChannel();

            channel.queueDeclare(QUEUE_NAME, false, false, false, null);

            System.out.println("Waiting for messages...");

            DeliverCallback deliverCallback = (consumerTag, delivery) -> {
                String json = new String(delivery.getBody(), "UTF-8");
                ObjectMapper mapper = new ObjectMapper();
                Pizza pizza = mapper.readValue(json, Pizza.class);

                System.out.println("Received Pizza:");
                System.out.println("ID: " + pizza.getId());
                System.out.println("Name: " + pizza.getName());
                System.out.println("Size: " + pizza.getSize());
                System.out.println("Price: $" + pizza.getPrice());
            };

            channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}