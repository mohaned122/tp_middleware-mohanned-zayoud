package org.example.Producer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.TimeoutException;

public class Producer {
    private static final String EXCHANGE_NAME = "trafficExchange";

    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel();
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== RabbitMQ Producer ===");
            System.out.println("Queues disponibles :");
            System.out.println("1️⃣ dashboardQueue");
            System.out.println("2️⃣ trafficQueue");
            System.out.println("3️⃣ accidentQueue");
            System.out.println("Tape 'exit' pour quitter.\n");

            while (true) {
                System.out.print("Choisis la file (1/2/3) ou 'exit' : ");
                String choice = scanner.nextLine().trim();

                if (choice.equalsIgnoreCase("exit")) {
                    System.out.println("Arrêt du producer...");
                    break;
                }

                String routingKey;
                switch (choice) {
                    case "1":
                        routingKey = "dashboard.update";
                        break;
                    case "2":
                        routingKey = "traffic.city.road";
                        break;
                    case "3":
                        routingKey = "accident.highway";
                        break;
                    default:
                        System.out.println("❌ Choix invalide !");
                        continue;
                }

                System.out.print("Entre ton message : ");
                String message = scanner.nextLine();

                channel.basicPublish(EXCHANGE_NAME, routingKey, null, message.getBytes());
                System.out.println("✅ Message envoyé à " + routingKey + " : " + message);
            }
        }
    }
}
