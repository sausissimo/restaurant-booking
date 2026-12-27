package com.bookingsystem.service;

import com.bookingsystem.interfaces.Notifier;
import com.bookingsystem.interfaces.ReservationRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class AppConfig {
    @Bean
    public ReservationRepository reservationRepository() {
        return new InMemoryReservationRepository();
    }

    @Bean
    public Notifier consoleNotifier() {
        return new ConsoleNotifier();
    }
    @Bean
    public Notifier SmsNotifier() {
        return new SmsNotifier();
    }
    @Bean
    public Notifier EmailNotifier() {
        return new EmailNotifier();
    }

    @Bean
    public ReservationService reservationService() {
        return new ReservationService(consoleNotifier(), reservationRepository());
    }
    @Bean
    public NotificationService notificationService() {
        return new NotificationService();
    }
}
