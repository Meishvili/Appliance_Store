package ge.appliancestore.appliance_store.catalog;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Testcontainers
public class ProductRepositoryIT {

  @Container
  @ServiceConnection
  static PostgreSQLContainer postgre = new PostgreSQLContainer("postgres:16");

  @Autowired
  private ProductRepository productRepository;

  @DynamicPropertySource
  static void props(DynamicPropertyRegistry registry) {
    registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
  }

  @Test
  @Transactional
  void decreaseStock_isAtomic_andNeverGoesNegative(){
    Product p =  productRepository.save(new Product("Samsung S24", new BigDecimal("750"), 3));

    int first = productRepository.decreaseStock(p.getId(),2);
    int second = productRepository.decreaseStock(p.getId(),2);

    assertEquals(1,first);
    assertEquals(0,second);
    assertEquals(1,productRepository.findById(p.getId()).orElseThrow().getStock());
  }
}
