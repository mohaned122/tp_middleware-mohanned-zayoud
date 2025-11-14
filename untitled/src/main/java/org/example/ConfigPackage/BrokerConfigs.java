package org.example.ConfigPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class BrokerConfigs {
    public static void main(String[] args) throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory. newConnection();
        Channel channel = connection.createChannel();

        String queue_name = "Welcome-Queue";
        channel.queueDeclare(queue_name,false,false,false,null);

        System. out.println("'Welcome-Queue' is successfully created!");

        channel.close();

        connection.close();
    }
}
