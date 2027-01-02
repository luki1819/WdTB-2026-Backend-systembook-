package pl.wsb.systembook.booking.dto;

import pl.wsb.systembook.booking.repository.RoomLoad;

public class RoomLoadDTO {

    private final String roomName;
    private final long bookings;
    private final Long attendees;

    public RoomLoadDTO(String roomName, long bookings, Long attendees) {
        this.roomName = roomName;
        this.bookings = bookings;
        this.attendees = attendees;
    }

    // mapowanie projekcji z repozytorium na DTO
    public static RoomLoadDTO from(RoomLoad r) {
        return new RoomLoadDTO(r.getRoomName(), r.getBookings(), r.getAttendees());
    }

    public String getRoomName() { return roomName; }

    public long getBookings() { return bookings; }

    public Long getAttendees() { return attendees; }
}