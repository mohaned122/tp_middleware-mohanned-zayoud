package org.example.config;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class BrokerConfig {
    public static void main(String[] args) throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // Création de l'exchange (type topic)
            String exchangeName = "trafficExchange";
            channel.exchangeDeclare(exchangeName, "topic");

            // Déclaration des files
            String q1 = "dashboardQueue";
            String q2 = "trafficQueue";
            String q3 = "accidentQueue";

            channel.queueDeclare(q1, false, false, false, null);
            channel.queueDeclare(q2, false, false, false, null);
            channel.queueDeclare(q3, false, false, false, null);

            // Liaison des files à l'exchange
            channel.queueBind(q1, exchangeName, "dashboard.#");
            channel.queueBind(q2, exchangeName, "traffic.*.*");
            channel.queueBind(q3, exchangeName, "accident.#");

            System.out.println("'Broker-Queue' is successfully created!");
        }
    }
}
