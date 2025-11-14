package org.example.producer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import org.example.config.BrokerConfig;

import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.TimeoutException;

public class Producer {

    private Channel channel;
    private Connection connection;

    public void connect() throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost"); // adjust if needed
        connection = factory.newConnection();
        channel = connection.createChannel();
    }

    public void sendDocument(String type, String format, String level, String content) throws IOException {
        String routingKey = String.format("%s.%s.%s", type, format, level);
        channel.basicPublish(BrokerConfig.EXCHANGE, routingKey, null, content.getBytes());
        System.out.println("📤 Document sent | routingKey = " + routingKey);
    }

    public void broadcast(String message) throws IOException {
        channel.basicPublish(BrokerConfig.EXCHANGE, "", null, message.getBytes());
        System.out.println("📤 Broadcast message sent: " + message);
    }

    public void close() throws IOException, TimeoutException {
        channel.close();
        connection.close();
    }

    public static void main(String[] args) throws IOException, TimeoutException {
        // Setup broker (queues, exchange)
        BrokerConfig.setup();

        Producer producer = new Producer();
        producer.connect();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("📌 Producer ready!");

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1 - Send document with metadata");
            System.out.println("2 - Broadcast message to all queues");
            System.out.println("3 - Exit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter document type (report, invoice, note): ");
                    String type = scanner.nextLine();
                    System.out.print("Enter format (pdf, docx, xlsx): ");
                    String format = scanner.nextLine();
                    System.out.print("Enter level (public, intern, confidential): ");
                    String level = scanner.nextLine();
                    System.out.print("Enter document content: ");
                    String content = scanner.nextLine();

                    producer.sendDocument(type, format, level, content);
                    break;

                case "2":
                    System.out.print("Enter broadcast message: ");
                    String msg = scanner.nextLine();
                    producer.broadcast(msg);;
                    break;

                case "3":
                    running = false;
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }

        producer.close();
        System.out.println("✅ Producer closed. Goodbye!");
        scanner.close();
    }}
