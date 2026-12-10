package ge.appliancestore.appliance_store.orders;

import java.math.BigDecimal;

public class Order {
  private final Long userID;
  private final String address;
  private OrderStatus status;
  private final BigDecimal total;

  public Order(Long userID, String address, OrderStatus status,BigDecimal total) {
    this.userID = userID;
    this.address = address;
    this.status = status;
    this.total = total;
  }

  public Long getUserID() {
    return userID;
  }
  public String getAddress() {
    return address;
  }
  public OrderStatus getStatus() {
    return status;
  }
  public BigDecimal getTotal() {
    return total;
  }
}
