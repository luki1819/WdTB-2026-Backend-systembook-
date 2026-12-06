package pl.wsb.systembook.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.systembook.booking.entity.Booking;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1BookingRepositoryTest {

    @Autowired
    private BookingRepository bookings;

    @Test
    @DisplayName("P1 Jakie rezerwacje dotyczą sal na podanym piętrze, od najwcześniejszego początku spotkania")
    void p1BookingsOnFloor() {
        List<Booking> found = bookings.findByRoom_FloorNumberOrderByTimeSlot_StartTimeAsc(1);

        assertThat(found)
                .extracting(Booking::getTitle)
                .containsExactly("Spotkanie zarządu", "Rozmowa rekrutacyjna");
    }
}