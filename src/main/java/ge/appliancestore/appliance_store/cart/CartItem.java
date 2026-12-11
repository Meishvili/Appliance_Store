package ge.appliancestore.appliance_store.cart;

import java.math.BigDecimal;

public class CartItem {
      private final Long productId;
      private final int quantity;
      private final BigDecimal price;

      public CartItem(Long productId, int quantity, BigDecimal price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
      }

      public Long getProductId() {
        return productId;
      }
      public int getQuantity() {
        return quantity;
      }
      public BigDecimal getPrice() {
        return price;
      }
}
