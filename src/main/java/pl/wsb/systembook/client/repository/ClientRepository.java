package pl.wsb.systembook.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.systembook.booking.entity.BookingStatus;
import pl.wsb.systembook.client.entity.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // P2: klienci, którzy mają co najmniej jedną rezerwację o podanym statusie (każdy raz)
    @Query("""
            select distinct c
            from Booking b join b.client c
            where b.status = :status
            """)
    List<Client> clientsWithBookingStatus(@Param("status") BookingStatus status);
}