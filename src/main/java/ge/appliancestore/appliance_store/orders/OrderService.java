package ge.appliancestore.appliance_store.orders;

import ge.appliancestore.appliance_store.cart.Cart;
import ge.appliancestore.appliance_store.cart.CartItem;
import ge.appliancestore.appliance_store.cart.CartService;
import ge.appliancestore.appliance_store.catalog.ProductRepository;
import ge.appliancestore.appliance_store.orders.Order;
import ge.appliancestore.appliance_store.orders.OrderRepository;
import ge.appliancestore.appliance_store.orders.OrderRequest;

import javax.swing.border.Border;
import java.math.BigDecimal;

public class OrderService {

  private final CartService cartService;
  private final ProductRepository productRepository;
  private final OrderRepository orderRepository;

  public OrderService(CartService cartService, ProductRepository productRepository, OrderRepository orderRepository) {
    this.cartService = cartService;
    this.productRepository = productRepository;
    this.orderRepository = orderRepository;
  }
  public Order createOrder(Long userId, OrderRequest request) {
      Cart cart = cartService.getCart(userId);

      for(CartItem item : cart.getItems()) {
        productRepository.decreaseStock(item.getProductId(), item.getQuantity());
      }

      Order order = new Order(userId,request.address(),OrderStatus.RECEIVED, BigDecimal.ZERO);
      return orderRepository.save(order);
  }
}