package pl.wsb.systembook.client.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.systembook.booking.entity.BookingStatus;
import pl.wsb.systembook.client.entity.Client;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ClientRepositoryTest {

    @Autowired
    private ClientRepository clients;

    @Test
    @DisplayName("P2 Którzy klienci mają co najmniej jedną rezerwację o podanym statusie")
    void p2ClientsWithBookingStatus() {
        List<Client> found = clients.clientsWithBookingStatus(BookingStatus.CONFIRMED);

        assertThat(found).hasSize(1);
        assertThat(found.get(0).getCompanyName()).isEqualTo("Nowak Consulting");
    }
}