package com.notification.notification_service.Service;

import com.notification.notification_service.NotificationDto;
import com.notification.notification_service.NotificationEntity;
import com.notification.notification_service.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository repo;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendNotification(NotificationDto dto) {
        // Save to DB
        NotificationEntity entity = new NotificationEntity();
        entity.setOrderId(dto.getOrderId());
        entity.setUserId(dto.getUserId());
        entity.setMessage(dto.getMessage());
        entity.setStatus("SENT");
        repo.save(entity);

        // Send Email
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("karabasayya.hiremath@dharbor.com"); // Replace with dynamic user email
            message.setSubject("Payment Notification");
            message.setText(dto.getMessage());
            mailSender.send(message);
            System.out.println("Email sent for orderId: " + dto.getOrderId());
        } catch (Exception e) {
            e.printStackTrace();
            entity.setStatus("FAILED");
            repo.save(entity);
        }
    }
}
