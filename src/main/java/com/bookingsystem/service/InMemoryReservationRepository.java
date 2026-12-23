package com.bookingsystem.service;

import com.bookingsystem.interfaces.ReservationRepository;

import java.util.ArrayList;

public class InMemoryReservationRepository implements ReservationRepository {
    private ArrayList<Reservation> list;

    @Override
    public void save(Reservation res) {
        list.add(res);
    }

    @Override
    public ArrayList<Reservation> findAll() {
        return list;
    }
}
