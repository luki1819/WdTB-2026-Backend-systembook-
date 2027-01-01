package pl.wsb.systembook.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.systembook.booking.application.BookingConflictException;
import pl.wsb.systembook.booking.application.BookingNotFoundException;
import pl.wsb.systembook.booking.application.ReferenceNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    // nie znaleziono rezerwacji o podanym id
    @ExceptionHandler(BookingNotFoundException.class)
    public ProblemDetail bookingNotFound(BookingNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // brak sali albo klienta
    @ExceptionHandler(ReferenceNotFoundException.class)
    public ProblemDetail referenceNotFound(ReferenceNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // np. zajęta sala zajęta ssala złamaniereguły biznesowej
    @ExceptionHandler(BookingConflictException.class)
    public ProblemDetail conflict(BookingConflictException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}