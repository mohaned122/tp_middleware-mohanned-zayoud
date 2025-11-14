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
        String queue_info = "info-Queue";
        channel.queueDeclare(queue_info,false,false,false,null);
        //warning
        String queue_warn = "warning-Queue";
        channel.queueDeclare(queue_warn,false,false,false,null);
        //error
        String queue_error = "error-Queue";
        channel.queueDeclare(queue_error,false,false,false,null);

        //cree les liaison
        channel.queueBind(queue_info, "exchange", "info.key");
        channel.queueBind(queue_warn, "exchange", "warning.key");
        channel.queueBind(queue_error, "exchange", "error.key");


        System. out.println("'Broker-Queue' is successfully created!");

        channel.close();
        connection.close();
    }
}
