package ge.appliancestore.appliance_store.orders;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderStatusTest {
  @Test
  public void received_canMoveToShipped() {
    assertTrue(OrderStatus.RECEIVED.canTransitionTo(OrderStatus.SHIPPED));
  }

  @Test
  public void shipped_canMoveToDelivered() {
    assertTrue(OrderStatus.SHIPPED.canTransitionTo(OrderStatus.DELIVERED));
  }

  @Test
  public void received_cannotSkipTo_toDelivered() {
    assertFalse(OrderStatus.RECEIVED.canTransitionTo(OrderStatus.DELIVERED));
  }

  @Test
  public void shipped_canMoveToReceived() {
    assertFalse(OrderStatus.SHIPPED.canTransitionTo(OrderStatus.RECEIVED));
  }

  @Test
  public void delivery_CannotMovie_AnyWhere(){
    assertFalse(OrderStatus.DELIVERED.canTransitionTo(OrderStatus.SHIPPED));
    assertFalse(OrderStatus.DELIVERED.canTransitionTo(OrderStatus.RECEIVED));
  }
}
