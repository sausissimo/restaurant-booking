package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;

public class ConsoleNotifier implements Notifier {

    @Override
    public void notify(String contact, String message) {
        System.out.printf("Console notification: %s, you have a message: %s\n", contact, message);
    }
}
