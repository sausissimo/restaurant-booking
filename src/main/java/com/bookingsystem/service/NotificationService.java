package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;

import java.util.ArrayList;

public class NotificationService {
    public NotificationService() {
    }
    public void sendToAll(ArrayList<Notifier> notifiers, String to, String message) {
        System.out.println("Notifying all given channels...");
        for (Notifier n : notifiers) {
            n.notify(to, message);
        }
    }
}
