package ge.appliancestore.appliance_store.orders;

public class InsufficientStockException extends RuntimeException {
  public InsufficientStockException(Long product_id) { super("Insufficient stock for product " + product_id); }
}
