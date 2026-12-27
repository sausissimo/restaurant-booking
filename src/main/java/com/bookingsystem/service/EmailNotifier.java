package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;

public class EmailNotifier implements Notifier {

    @Override
    public void notify(String contact, String message) {
        System.out.printf("Email notification: %s, you have a message: %s\n", contact, message);
    }
}
