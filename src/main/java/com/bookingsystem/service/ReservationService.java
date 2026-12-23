package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;
import com.bookingsystem.interfaces.ReservationRepository;

public class ReservationService {
    private final Notifier notifier;
    private final ReservationRepository reservationRepository;

    public ReservationService(Notifier notifier, ReservationRepository reservationRepository) {
        this.notifier = notifier;
        this.reservationRepository = reservationRepository;
    }

    public void book(Reservation reservation) {
        if (reservation.getName().isBlank() ||
            reservation.getCount() == 0
        ) {
            System.out.println("ERROR: invalid reservation data.");
            return;
        }
        reservationRepository.save(reservation);
        notifier.notify(reservation.getName(),
                "A reservation is created: %s\n".formatted(reservation.toString())
        );
    }
}
