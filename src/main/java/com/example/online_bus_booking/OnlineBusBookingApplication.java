package com.example.online_bus_booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class OnlineBusBookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineBusBookingApplication.class, args);
        System.out.println(" Online Bus Booking Application has started!");
	}
}
