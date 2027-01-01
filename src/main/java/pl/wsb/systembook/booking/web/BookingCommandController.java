package pl.wsb.systembook.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.systembook.booking.application.BookingCommandService;
import pl.wsb.systembook.booking.dto.BookingResponseDTO;
import pl.wsb.systembook.booking.dto.NewBookingRequestDTO;

import java.net.URI;

@RestController
@RequestMapping("/api/bookings")
public class BookingCommandController {

    private final BookingCommandService service;

    public BookingCommandController(BookingCommandService service) {
        this.service = service;
    }

    // POST /api/bookings: nowa rezerwacja, odpowiedź 201
    @PostMapping
    public ResponseEntity<BookingResponseDTO> book(@Valid @RequestBody NewBookingRequestDTO request) {
        BookingResponseDTO saved = service.book(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}