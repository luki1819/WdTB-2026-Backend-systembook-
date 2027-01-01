package pl.wsb.systembook.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systembook.booking.dto.BookingResponseDTO;
import pl.wsb.systembook.booking.repository.BookingRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookings;

    public BookingService(BookingRepository bookings) {
        this.bookings = bookings;
    }

    public List<BookingResponseDTO> all() {
        return bookings.findAll().stream().map(BookingResponseDTO::from).toList();
    }
}