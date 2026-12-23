package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;

public class SmsNotifier implements Notifier {

    @Override
    public void notify(String contact, String message) {
        System.out.printf("SMS notification: %s, you have a message: %s\n", contact, message);
    }
}
