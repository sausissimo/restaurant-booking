package com.bookingsystem.config;

import com.bookingsystem.interfaces.Notifier;
import com.bookingsystem.interfaces.ReservationRepository;
import com.bookingsystem.service.ConsoleNotifier;
import com.bookingsystem.service.InMemoryReservationRepository;
import com.bookingsystem.service.ReservationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Notifier notifier() {
        return new ConsoleNotifier();
    }

    @Bean
    public ReservationRepository reservationRepository() {
        return new InMemoryReservationRepository();
    }

    @Bean
    public ReservationService reservationService(Notifier notifier, ReservationRepository reservationRepository) {
        return new ReservationService(notifier, reservationRepository);
    }
}
