/**
 * Project: Lab 4 - Pizza Messaging System
 * Purpose Details: Sends Pizza object as JSON using RabbitMQ
 * Course: IST 242, Section 001
 * Author: Luka Nikabadze
 * Date Developed: 2026-03-30
 * Last Date Changed: 2026-03-30
 * Rev: 1.0
 */
package com.lab4;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class RabbitMQSender {

    private final static String QUEUE_NAME = "pizzaQueue";

    public static void main(String[] args) {
        try {
            Pizza pizza = new Pizza(1, "Pepperoni", "Large", 12.99);

            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(pizza);

            ConnectionFactory factory = new ConnectionFactory();
            factory.setHost("localhost");

            Connection connection = factory.newConnection();
            Channel channel = connection.createChannel();

            channel.queueDeclare(QUEUE_NAME, false, false, false, null);

            channel.basicPublish("", QUEUE_NAME, null, json.getBytes());
            System.out.println("Sent: " + json);

            channel.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}