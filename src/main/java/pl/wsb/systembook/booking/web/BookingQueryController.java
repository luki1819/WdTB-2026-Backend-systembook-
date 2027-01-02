package pl.wsb.systembook.booking.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.systembook.booking.application.BookingQueryService;
import pl.wsb.systembook.booking.dto.BookingResponseDTO;
import pl.wsb.systembook.booking.dto.RoomLoadDTO;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingQueryController {

    private final BookingQueryService service;

    public BookingQueryController(BookingQueryService service) {
        this.service = service;
    }

    // GET /api/bookings/1: jedna rezerwacja
    @GetMapping("/bookings/{id}")
    public BookingResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/reports/room-load: raport obłożenia sal
    @GetMapping("/reports/room-load")
    public List<RoomLoadDTO> roomLoad() {
        return service.roomLoad();
    }
}