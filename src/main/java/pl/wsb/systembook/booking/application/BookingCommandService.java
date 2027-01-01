package pl.wsb.systembook.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systembook.booking.dto.BookingResponseDTO;
import pl.wsb.systembook.booking.dto.NewBookingRequestDTO;
import pl.wsb.systembook.booking.entity.Booking;
import pl.wsb.systembook.booking.entity.BookingStatus;
import pl.wsb.systembook.booking.entity.TimeSlot;
import pl.wsb.systembook.booking.repository.BookingRepository;
import pl.wsb.systembook.client.entity.Client;
import pl.wsb.systembook.client.repository.ClientRepository;
import pl.wsb.systembook.room.entity.ConferenceRoom;
import pl.wsb.systembook.room.repository.ConferenceRoomRepository;

import java.time.LocalDateTime;

@Service
@Transactional
public class BookingCommandService {

    private final BookingRepository bookings;
    private final ConferenceRoomRepository rooms;
    private final ClientRepository clients;

    public BookingCommandService(BookingRepository bookings,
                                 ConferenceRoomRepository rooms,
                                 ClientRepository clients) {
        this.bookings = bookings;
        this.rooms = rooms;
        this.clients = clients;
    }

    public BookingResponseDTO book(NewBookingRequestDTO request) {
        ConferenceRoom room = rooms.findById(request.getRoomId())
                .orElseThrow(() -> new ReferenceNotFoundException("sala", request.getRoomId()));
        Client client = clients.findById(request.getClientId())
                .orElseThrow(() -> new ReferenceNotFoundException("klient", request.getClientId()));

        // reguła 1: sala musi pomieścić wszystkich uczestników
        if (request.getAttendees() > room.getCapacity()) {
            throw new BookingConflictException("Sala " + room.getName() + " ma "
                    + room.getCapacity() + " miejsc, a zgłoszono " + request.getAttendees() + " uczestników");
        }
        // reguła 2: brak podwójnych rezerwacji tej samej sali w tym terminie
        if (bookings.existsOverlapping(room.getId(), request.getStartTime(),
                request.getEndTime(), BookingStatus.CANCELLED)) {
            throw new BookingConflictException("Sala " + room.getName()
                    + " jest już zarezerwowana w tym terminie");
        }

        Booking saved = bookings.save(new Booking(
                request.getTitle(),
                BookingStatus.PENDING,
                request.getAttendees(),
                LocalDateTime.now(),
                new TimeSlot(request.getStartTime(), request.getEndTime()),
                room,
                client));
        return BookingResponseDTO.from(saved);
    }
}