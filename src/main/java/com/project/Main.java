package com.project;

import com.project.model.Room;
import com.project.services.RoomService;
import com.project.util.DB;

import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Optional: test DB connection once at start
        try (Connection conn = DB.getConnection()) {
            System.out.println("DB Connected!");
        } catch (Exception e) {
            System.out.println("Failed to connect to DB");
            e.printStackTrace();
            return; // stop program if DB not reachable
        }

        RoomService roomService = new RoomService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Hostel Room Management =====");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Update Room Availability (toggle)");
            System.out.println("4. Delete Room");
            System.out.println("5. Search Room by Type");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: {
                    // Add room
                    try {
                        System.out.print("Enter room number: ");
                        int roomNo = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter room type (e.g. AC / Non-AC): ");
                        String type = sc.nextLine();

                        System.out.print("Enter price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Is room available? (1 for Yes, 0 for No): ");
                        int av = Integer.parseInt(sc.nextLine());
                        boolean available = (av == 1);

                        roomService.addRoom(new Room(roomNo, type, price, available));
                    } catch (Exception e) {
                        System.out.println("Error while adding room: " + e.getMessage());
                    }
                    break;
                }

                case 2: {
                    // View all rooms
                    roomService.viewAllRoom();
                    break;
                }

                case 3: {
                    // Update availability (toggle)
                    try {
                        System.out.print("Enter room number to toggle availability: ");
                        int roomNo = Integer.parseInt(sc.nextLine());
                        roomService.updateAvailability(roomNo);
                    } catch (Exception e) {
                        System.out.println("Error while updating availability: " + e.getMessage());
                    }
                    break;
                }

                case 4: {
                    // Delete room
                    try {
                        System.out.print("Enter room number to delete: ");
                        int roomNo = Integer.parseInt(sc.nextLine());
                        roomService.deleteRoom(roomNo);
                    } catch (Exception e) {
                        System.out.println("Error while deleting room: " + e.getMessage());
                    }
                    break;
                }

                case 5: {
                    // Search by type
                    System.out.print("Enter room type to search (e.g. AC / Non-AC): ");
                    String type = sc.nextLine();
                    roomService.searchByType(type);
                    break;
                }

                case 6: {
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                }

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
