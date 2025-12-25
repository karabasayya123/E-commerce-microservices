package com.notification.notification_service;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class KafkaNotificationConsumer {

    private final NotificationRepository repo;
    private final JavaMailSender mailSender;

    public KafkaNotificationConsumer(NotificationRepository repo, JavaMailSender mailSender) {
        this.repo = repo;
        this.mailSender = mailSender;
    }

    @KafkaListener(topics = "payment-events", groupId = "notification-group")
    public void consumePayment(PaymentEvent event) {
        System.out.println("Received PaymentEvent: OrderId = " + event.getOrderId() +
                ", Status = " + event.getStatus());

        // Save notification to DB
        NotificationEntity notification = new NotificationEntity();
        notification.setUserId(event.getUserId());
        notification.setOrderId(event.getOrderId());
        notification.setMessage("Your payment of ₹" + event.getAmount() +
                " for order " + event.getOrderId() + " is " + event.getStatus());
        notification.setStatus("SENT");
        repo.save(notification);

        // Send email
        sendEmail(event);
    }

    private void sendEmail(PaymentEvent event) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("user-email@example.com"); // Replace with dynamic user email if available
        message.setSubject("Payment Status for Order " + event.getOrderId());
        message.setText("Hello,\n\nYour payment of ₹" + event.getAmount() +
                " for order " + event.getOrderId() + " is " + event.getStatus() +
                ".\n\nThank you for using our service!");
        mailSender.send(message);

        System.out.println("Email sent for OrderId: " + event.getOrderId());
    }
}
