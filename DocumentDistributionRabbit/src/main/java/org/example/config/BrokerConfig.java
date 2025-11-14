package org.example.config;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class BrokerConfig {
    public  static String EXCHANGE = "documentDistributionExchange";
    public static void setup() throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // Création de l'exchange
            String exchangeName = "documentDistributionExchange";
            String fanout = "all";
            channel.exchangeDeclare(exchangeName, "topic");
            channel.exchangeDeclare(fanout,"fanout", true);

            // Déclaration des files
            String q1 = "financialQueue";
            String q2 = "communicationQueue";
            String q3 = "HRQueue";

            channel.queueDeclare(q1, false, false, false, null);
            channel.queueDeclare(q2, false, false, false, null);
            channel.queueDeclare(q3, false, false, false, null);


            // Bind HRQueue → only confidential pdf reports
            channel.queueBind(q1, exchangeName, "report.pdf.confidential");

            // Bind CommunicationQueue → all public documents
            channel.queueBind(q2, exchangeName, "*.*.public");

            // Bind FinancialQueue → invoices or reports
            channel.queueBind(q3, exchangeName, "invoice.*.*");
            channel.queueBind(q3, exchangeName, "report.*.*");

            // bind fanout to all
            channel.queueBind(q2, fanout, "");
            channel.queueBind(q1, fanout, "");
            channel.queueBind(q3, fanout, "");

            System.out.println("'Broker-Queue' is successfully created!");
        }
    }

}
