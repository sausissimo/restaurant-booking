package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        InMemoryReservationRepository repository = new InMemoryReservationRepository();
        Notifier notifier = new ConsoleNotifier();
        ReservationService service = new ReservationService(notifier, repository);

        Reservation res = new Reservation(
                "name1",
                "contact1",
                3,
                LocalTime.parse("13:00:00")
        );
        service.book(res);
    }
}
