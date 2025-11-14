package org.example.producer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.concurrent.TimeoutException;

public class RabbitProducer {
    public static void main(String[] args)
            throws NoSuchAlgorithmException, KeyManagementException, URISyntaxException, IOException, TimeoutException {


        // --- PRODUCTEUR (Publisher / Sender)
        ConnectionFactory factory= new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel=connection. createChannel();

        // 1.Création du message à envoyer
        String msg_info = "info: backup completed at " + LocalDateTime.now();
        String msg_warning = "warning: API response time exceeded " + LocalDateTime.now();
        String msg_error =  "error: 'auth' service crashed unexpectedly " + LocalDateTime.now();

        // 2.Envoi du message via le Default Exchange - info
        String exchange_name="exchange";
        String routing_key = "info.key";
        channel.basicPublish(exchange_name, routing_key,false,null,msg_info.getBytes());

        // 2.Envoi du message via le Default Exchange - warning
        routing_key = "warning.key";
        channel.basicPublish(exchange_name, routing_key,false,null,msg_warning.getBytes());

        // 2.Envoi du message via le Default Exchange - error
        routing_key = "error.key";
        channel.basicPublish(exchange_name, routing_key,false,null,msg_error.getBytes());

        // 3.Confirmation dans la console
        System.out.println("Our message is successfully published! \nLet's take a look at the consumer");

        channel.close();
        connection.close();
    }

}
