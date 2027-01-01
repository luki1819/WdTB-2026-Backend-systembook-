package pl.wsb.systembook.booking.dto;

import pl.wsb.systembook.booking.entity.Booking;
import pl.wsb.systembook.booking.entity.BookingStatus;

import java.time.LocalDateTime;

public class BookingResponseDTO {

    private final Long id;
    private final String title;
    private final BookingStatus status;
    private final Integer attendees;
    private final String roomName;
    private final String clientCompany;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    public BookingResponseDTO(Long id, String title, BookingStatus status, Integer attendees,
                              String roomName, String clientCompany,
                              LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.attendees = attendees;
        this.roomName = roomName;
        this.clientCompany = clientCompany;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // mapowanie encja -> DTO w jednym miejscu
    public static BookingResponseDTO from(Booking b) {
        return new BookingResponseDTO(
                b.getId(),
                b.getTitle(),
                b.getStatus(),
                b.getAttendees(),
                b.getRoom().getName(),
                b.getClient().getCompanyName(),
                b.getTimeSlot().getStartTime(),
                b.getTimeSlot().getEndTime());
    }

    public Long getId() { return id; }

    public String getTitle() { return title; }

    public BookingStatus getStatus() { return status; }

    public Integer getAttendees() { return attendees; }

    public String getRoomName() { return roomName; }

    public String getClientCompany() { return clientCompany; }

    public LocalDateTime getStartTime() { return startTime; }

    public LocalDateTime getEndTime() { return endTime; }
}