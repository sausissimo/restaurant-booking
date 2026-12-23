package com.bookingsystem.service;

import java.time.LocalTime;

public class Reservation {
    private String name;
    private String contact;
    private int count;
    private LocalTime time;

    public Reservation(String name, String contact, int count, LocalTime time) {
        this.name = name;
        this.contact = contact;
        this.count = count;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public int getCount() {
        return count;
    }

    public LocalTime getTime() {
        return time;
    }

    @Override
    public String toString() {
        return  "Name:" + name +
                ", contact: " + contact +
                ", count: " + count +
                ", time: " + time;
    }

}
