package com.bookingsystem.interfaces;

import com.bookingsystem.service.Reservation;

import java.util.ArrayList;

public interface ReservationRepository {
    public void save(Reservation res);
    public ArrayList<Reservation> findAll();
}
