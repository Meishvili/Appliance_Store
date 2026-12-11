package ge.appliancestore.appliance_store.orders;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderStatusTest {
  @Test
  public void orderStatusTest() {
    assertTrue(OrderStatus.RECEIVED.RECEIVED.canTransitionTo(OrderStatus.RECEIVED));
  }
}
