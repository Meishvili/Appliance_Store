package ge.appliancestore.appliance_store.cart;

import java.math.BigDecimal;

public class CartItem {
      private final Long productId;
      private final Long quantity;
      private final BigDecimal price;

      public CartItem(Long productId, Long quantity, BigDecimal price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
      }

      public Long getProductId() {
        return productId;
      }
      public Long getQuantity() {
        return quantity;
      }
      public BigDecimal getPrice() {
        return price;
      }
}
