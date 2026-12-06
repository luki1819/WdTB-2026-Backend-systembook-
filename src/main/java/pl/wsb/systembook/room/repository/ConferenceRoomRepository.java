package pl.wsb.systembook.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.systembook.room.entity.ConferenceRoom;

public interface ConferenceRoomRepository extends JpaRepository<ConferenceRoom, Long> {
}