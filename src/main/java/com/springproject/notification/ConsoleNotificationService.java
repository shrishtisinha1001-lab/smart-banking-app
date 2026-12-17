package com.springproject.notification;

import org.springframework.stereotype.Service;

@Service
public class ConsoleNotificationService implements NotificationService {
    @Override

    public void send(String message) {
        System.out.println("----------------------------");
        System.out.println("Console Notification: " + message);
        System.out.println("----------------------------");
    }
}
