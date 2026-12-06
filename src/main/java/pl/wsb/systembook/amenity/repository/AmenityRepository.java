package pl.wsb.systembook.amenity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.systembook.amenity.entity.Amenity;

public interface AmenityRepository extends JpaRepository<Amenity, Long> {
}