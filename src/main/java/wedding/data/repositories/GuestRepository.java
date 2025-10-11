package wedding.data.repositories;

import org.springframework.data.repository.CrudRepository;
import wedding.data.entities.GuestEntity;

public interface GuestRepository extends CrudRepository<GuestEntity, Long> {
}
