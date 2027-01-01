package pl.wsb.systembook.booking.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.systembook.booking.application.BookingService;
import pl.wsb.systembook.booking.dto.BookingResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // GET /api/bookings: lista rezerwacji
    @GetMapping
    public List<BookingResponseDTO> all() {
        return service.all();
    }
}