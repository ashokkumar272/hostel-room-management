package com.project.services;

import com.project.model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static com.project.util.DB.getConnection;

public class RoomService {
    public void addRoom(Room room){

        try (Connection c = getConnection()) {

            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO room (roomNo, type, price, available) VALUES (?, ?, ?, ?)"
            );

            ps.setInt(1, room.roomNo);
            ps.setString(2, room.type);
            ps.setDouble(3, room.price);
            ps.setBoolean(4, room.available);

            ps.executeUpdate();

            System.out.println("Room number " + room.roomNo + " added successfully.");


        } catch (SQLException e) {
            System.out.println(e);
        }

    }

    public void viewAllRoom(){
        try(Connection c = getConnection()) {

            PreparedStatement ps = c.prepareStatement("SELECT * FROM room");

            ResultSet rs = ps.executeQuery();

            System.out.println("roomNo | type | price | available");
            System.out.println("------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("roomNo") + " | " +
                                rs.getString("type") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getBoolean("available")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public void updateAvailability(int roomNo) {
        try (Connection c = getConnection()) {

            // 1. Read current availability
            PreparedStatement ps1 = c.prepareStatement(
                    "SELECT available FROM room WHERE roomNo = ?"
            );

            ps1.setInt(1, roomNo);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                System.out.println("Room not found!");
                return;
            }

            boolean current = rs.getBoolean("available");

            rs.close();
            ps1.close();

            // 2. Update availability to opposite
            PreparedStatement ps2 = c.prepareStatement(
                    "UPDATE room SET available = ? WHERE roomNo = ?"
            );

            ps2.setBoolean(1, !current);
            ps2.setInt(2, roomNo);

            ps2.executeUpdate();
            ps2.close();

            System.out.println("Availability updated for room " + roomNo);

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void deleteRoom(int roomNo) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "DELETE FROM room WHERE roomNo = ?"
             )) {

            ps.setInt(1, roomNo);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Room deleted: " + roomNo);
            else
                System.out.println("Room not found!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void searchByType(String type) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM room WHERE type = ?"
             )) {

            ps.setString(1, type);

            ResultSet rs = ps.executeQuery();

            System.out.println("roomNo | type | price | available");
            System.out.println("----------------------------------");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("roomNo") + " | " +
                                rs.getString("type") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getBoolean("available")
                );
            }

            if (!found)
                System.out.println("No rooms found with type: " + type);

            rs.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }


}
