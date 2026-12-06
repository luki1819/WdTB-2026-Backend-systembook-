package pl.wsb.systembook.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.systembook.booking.entity.Booking;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByRoom_Name(String name);

    // P1: rezerwacje sal na podanym piętrze, od najwcześniejszego początku spotkania
    List<Booking> findByRoom_FloorNumberOrderByTimeSlot_StartTimeAsc(Integer floorNumber);

    // P3: wykorzystanie sal: liczba rezerwacji i suma uczestników, od największej liczby rezerwacji
    @Query("""
            select r.name as roomName, count(b) as bookings, sum(b.attendees) as attendees
            from Booking b join b.room r
            group by r.name
            order by count(b) desc, sum(b.attendees) desc
            """)
    List<RoomLoad> roomLoad();
}