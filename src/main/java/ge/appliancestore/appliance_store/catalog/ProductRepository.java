package ge.appliancestore.appliance_store.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
  @Modifying(clearAutomatically = true)
  @Query("UPDATE Product p set p.stock = p.stock - :qty WHERE p.id = :id  AND p.stock >= :qty")
  int decreaseStock(@Param("id") Long id, @Param("qty") int quantity);
}
