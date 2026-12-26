package com.bookingsystem.service;

import com.bookingsystem.config.AppConfig;
import com.bookingsystem.interfaces.Notifier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            ReservationService reservationService = context.getBean(ReservationService.class);
            Reservation res = new Reservation(
                    "name1",
                    "contact1",
                    3,
                    LocalTime.parse("13:00:00")
            );
            reservationService.book(res);
        }
    }
}
