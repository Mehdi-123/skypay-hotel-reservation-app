package main.java.com.hotel.service;

import main.java.com.hotel.domain.Booking;
import main.java.com.hotel.domain.Room;
import main.java.com.hotel.domain.RoomType;
import main.java.com.hotel.domain.User;

import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Service {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int price) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                r.update(roomType, price);
                return;
            }
        }
        rooms.add(new Room(roomNumber, roomType, price));
    }

    public void setUser(int userId, int balance) {
        for (User u : users) {
            if (u.getId() == userId) {
                return;
            }
        }
        users.add(new User(userId, balance));
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        if (!checkIn.before(checkOut)) {
            throw new IllegalArgumentException("Invalid booking period");
        }

        User user = users.stream()
                .filter(u -> u.getId() == userId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Room room = rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        for (Booking b : bookings) {
            if (b.overlaps(checkIn, checkOut) && b.toString().contains("roomNumber=" + roomNumber)) {
                throw new IllegalStateException("Room already booked");
            }
        }

        long nights = TimeUnit.DAYS.convert(
                checkOut.getTime() - checkIn.getTime(),
                TimeUnit.MILLISECONDS
        );

        int totalPrice = (int) nights * room.getPricePerNight();

        if (user.getBalance() < totalPrice) {
            throw new IllegalStateException("Insufficient balance");
        }

        user.debit(totalPrice);
        bookings.add(new Booking(user, room, checkIn, checkOut));

        System.out.println(
                "Booking successful: User " + userId +
                        " booked Room " + roomNumber +
                        " from " + checkIn +
                        " to " + checkOut +
                        " (" + totalPrice + ")"
        );
    }

    public void printAll() {
        System.out.println("-- ROOMS --");
        for (int i = rooms.size() - 1; i >= 0; i--) {
            System.out.println(rooms.get(i));
        }

        System.out.println("-- BOOKINGS --");
        for (int i = bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }

    public void printAllUsers() {
        System.out.println("-- USERS --");
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }
    }
}
