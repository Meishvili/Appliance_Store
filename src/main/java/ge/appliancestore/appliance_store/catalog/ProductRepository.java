package ge.appliancestore.appliance_store.catalog;

public interface ProductRepository {
  int decreaseStock(Long productId, int quantity);
}
