
package pl.wsb.systembook.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import org.springframework.test.context.jdbc.SqlConfig;

@DataJpaTest
class P3BookingRepositoryTest {

    @Autowired
    private BookingRepository bookings;

    @Test
    @Sql(scripts = "/sql/p3.sql", config = @SqlConfig(encoding = "UTF-8"))
    @DisplayName("P3 Jak wykorzystywane są sale: liczba rezerwacji i uczestników w każdej sali")
    void p3RoomUsage() {
        List<RoomLoad> load = bookings.roomLoad();

        assertThat(load).hasSize(3);
        assertThat(load.get(0).getRoomName()).isEqualTo("Sala Odra");
        assertThat(load.get(0).getBookings()).isEqualTo(2L);
        assertThat(load.get(0).getAttendees()).isEqualTo(16L);
        assertThat(load.get(1).getRoomName()).isEqualTo("Sala Ślęża");
    }
}