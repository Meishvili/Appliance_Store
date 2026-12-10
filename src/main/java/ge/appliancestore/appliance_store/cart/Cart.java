package ge.appliancestore.appliance_store.cart;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<CartItem> Items;
    public Cart(List<CartItem> items) {
        this.Items = items;
    }
    public List<CartItem> getItems() {
      return Items;
    }
}
