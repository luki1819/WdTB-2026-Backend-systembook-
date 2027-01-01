package pl.wsb.systembook.booking.application;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(Long id) {
        super("Nie ma rezerwacji o numerze " + id);
    }
}