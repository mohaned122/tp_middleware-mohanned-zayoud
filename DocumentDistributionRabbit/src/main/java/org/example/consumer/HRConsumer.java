package org.example.consumer;


import com.rabbitmq.client.*;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class HRConsumer {

    public static void main(String[] args) throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost"); // adjust if needed

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("👤 HRConsumer is waiting for messages...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println("📥 HRConsumer received: " + message);
        };

        channel.basicConsume("HRQueue", true, deliverCallback, consumerTag -> { });
    }
}
