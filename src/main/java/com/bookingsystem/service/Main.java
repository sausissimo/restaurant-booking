package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            InMemoryReservationRepository repository = context.getBean(InMemoryReservationRepository.class);
            ReservationService service = context.getBean(ReservationService.class);
            Notifier emailNotifier = context.getBean(EmailNotifier.class);
            Notifier SmsNotifier = context.getBean(SmsNotifier.class);
            Reservation res1 = new Reservation(
                    "name1",
                    "contact1",
                    3,
                    LocalTime.parse("13:00:00")
            );
            Reservation res2 = new Reservation(
                    "name2",
                    "contact2",
                    30,
                    LocalTime.parse("13:00:00")
            );

            service.book(res1);
            service.book(res2);
            NotificationService notificationService = context.getBean(NotificationService.class);
            notificationService.sendToAll(
                    new ArrayList<Notifier>(List.of(emailNotifier, SmsNotifier)),
                    res1.getContact(),
                    "A reservation is created for you."
            );

            ReservationService service2 = context.getBean(ReservationService.class);
            System.out.println(service == service2);
            System.out.println(service.equals(service2));

//            Notifier ConsoleNotifier1 = context.getBean(Notifier.class);
//            Notifier ConsoleNotifier2 = context.getBean(Notifier.class); see README.md
        }
    }
}
