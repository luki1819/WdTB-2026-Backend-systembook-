package pl.wsb.systembook.booking.application;

public class ReferenceNotFoundException extends RuntimeException {

    public ReferenceNotFoundException(String czego, Long id) {
        super("Nie znaleziono: " + czego + " o numerze " + id);
    }
}