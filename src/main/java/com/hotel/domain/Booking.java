package main.java.com.hotel.domain;

import java.util.Date;

public class Booking {
    private int userId;
    private int roomNumber;
    private RoomType roomTypeAtBooking;
    private int pricePerNightAtBooking;
    private Date checkIn;
    private Date checkOut;

    public Booking(User user, Room room, Date checkIn, Date checkOut) {
        this.userId = user.getId();
        this.roomNumber = room.getRoomNumber();
        this.roomTypeAtBooking = room.getType();
        this.pricePerNightAtBooking = room.getPricePerNight();
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public boolean overlaps(Date start, Date end) {
        return start.before(checkOut) && end.after(checkIn);
    }

    @Override
    public String toString() {
        return "Booking{userId=" + userId +
                ", roomNumber=" + roomNumber +
                ", roomType=" + roomTypeAtBooking +
                ", pricePerNight=" + pricePerNightAtBooking +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut + "}";
    }
}
