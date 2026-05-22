package com.stayease.ui;

import com.stayease.exception.GlobalExceptionHandler;
import com.stayease.service.BookingService;
import com.stayease.service.PaymentService;
import com.stayease.service.RoomService;

import java.util.Scanner;

public class MainMenuUI {

    private final Scanner scanner = new Scanner(System.in);

    private final RoomService roomService = new RoomService();
    private final BookingService bookingService = new BookingService();
    private final PaymentService paymentService = new PaymentService();

    public void start() {

        while (true) {
            try {
                System.out.println("""
                        
                        ===== STAYEASE HOTEL MANAGEMENT =====
                        1. View Rooms
                        2. View Bookings
                        3. View Payments
                        4. Total Revenue Report
                        5. Exit
                        Enter choice:
                        """);

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> roomService.viewAllRooms();
                    case 2 -> bookingService.viewAllBookings();
                    case 3 -> paymentService.viewAllPayments();
                    case 4 -> paymentService.showTotalRevenue();
                    case 5 -> {
                        System.out.println("Thank you for using StayEase");
                        return;
                    }
                    default -> System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                GlobalExceptionHandler.handle(e);
            }
        }
    }
}