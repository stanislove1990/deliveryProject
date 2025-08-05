package deliveryProject.repository;

import deliveryProject.domain.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    @Override
    Optional<Delivery> findById(Long aLong);
}
