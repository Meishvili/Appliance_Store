package ge.appliancestore.appliance_store.catalog;

public interface ProductService {
  int decreaseStock(Long productId, int quantity);
}
