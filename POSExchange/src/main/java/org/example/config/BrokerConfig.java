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

        Connection connection = factory. newConnection();
        Channel channel = connection.createChannel();

        //cree les exchange
        channel.exchangeDeclare("exchange", "topic");

        //info
        String queue_tn = "tunisia-Queue";
        channel.queueDeclare(queue_tn,false,false,false,null);
        //warning
        String queue_br = "barcelone-Queue";
        channel.queueDeclare(queue_br,false,false,false,null);
        //error
        String queue_all = "all-Queue";
        channel.queueDeclare(queue_all,false,false,false,null);

        //cree les liaison
        channel.queueBind(queue_tn, "exchange", "*.tunisia.*");
        channel.queueBind(queue_br, "exchange", "*.barcelone.*");
        channel.queueBind(queue_all, "exchange", "*.*.stock");


        System. out.println("'Broker-Queue' is successfully created!");

        channel.close();
        connection.close();
    }
}
