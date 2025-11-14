package org.example.producer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.concurrent.TimeoutException;

public class ProducerPos {
    public static void main(String[] args)
            throws NoSuchAlgorithmException, KeyManagementException, URISyntaxException, IOException, TimeoutException {


        // --- PRODUCTEUR (Publisher / Sender)
        ConnectionFactory factory= new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);
        Scanner sc = new Scanner(System.in);

        Connection connection = factory.newConnection();
        Channel channel=connection. createChannel();


        // 1.Création du message à envoyer
        String sousse = "hello from tunisie sousse " + LocalDateTime.now();
        String monastir =  "hello from monastir " + LocalDateTime.now();
        String madrid = "hello from spain madrid to all " + LocalDateTime.now();
        String bercelone =  "hello from  barcelone we need refund " + LocalDateTime.now();
        String spain =  "hello from spain barcelone we need stock " + LocalDateTime.now();

        // 2.Envoi du message via le Default Exchange - info
        String exchange_name="exchange";
        String routing_key = "tunisia.sousse.sale";
        channel.basicPublish(exchange_name, routing_key,false,null,sousse.getBytes());

        // 2.Envoi du message via le Default Exchange - warning
        routing_key = "tunisia.monastir.sale";
        channel.basicPublish(exchange_name, routing_key,false,null,monastir.getBytes());

        // 2.Envoi du message via le Default Exchange - error
        routing_key = "spain.madrid.stock";
        channel.basicPublish(exchange_name, routing_key,false,null,madrid.getBytes());

        // 2.Envoi du message via le Default Exchange - error
        routing_key = "spain.barcelone.refund";
        channel.basicPublish(exchange_name, routing_key,false,null,madrid.getBytes());

        // 2.Envoi du message via le Default Exchange - error
        routing_key = "spain.madrid.refund";
        channel.basicPublish(exchange_name, routing_key,false,null,spain.getBytes());

        // 3.Confirmation dans la console
        System.out.println("Our message is successfully published! \nLet's take a look at the consumer");

        channel.close();
        connection.close();
    }

}
