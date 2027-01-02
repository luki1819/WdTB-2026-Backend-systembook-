package pl.wsb.systembook.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systembook.booking.dto.BookingResponseDTO;
import pl.wsb.systembook.booking.dto.RoomLoadDTO;
import pl.wsb.systembook.booking.repository.BookingRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingQueryService {

    private final BookingRepository bookings;

    public BookingQueryService(BookingRepository bookings) {
        this.bookings = bookings;
    }

    // jedna rezerwacja; gdy jej nie ma, rzucamy wyjątek (ApiErrors zamieni go na 404)
    public BookingResponseDTO byId(Long id) {
        return bookings.findById(id)
                .map(BookingResponseDTO::from)
                .orElseThrow(() -> new BookingNotFoundException(id));
    }

    // raport P3: liczba rezerwacji i uczestników w każdej sali
    public List<RoomLoadDTO> roomLoad() {
        return bookings.roomLoad().stream().map(RoomLoadDTO::from).toList();
    }
}