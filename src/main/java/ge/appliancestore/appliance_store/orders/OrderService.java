package ge.appliancestore.orders;

import ge.appliancestore.appliance_store.cart.CartService;
import ge.appliancestore.appliance_store.catalog.ProductRepository;
import ge.appliancestore.appliance_store.orders.Order;
import ge.appliancestore.appliance_store.orders.OrderRepository;
import ge.appliancestore.appliance_store.orders.OrderRequest;

public class OrderService {

  private final CartService cartService;
  private final ProductRepository productRepository;
  private final OrderRepository orderRepository;

  public OrderService(CartService cartService, ProductRepository productRepository, OrderRepository orderRepository) {
    this.cartService = cartService;
    this.productRepository = productRepository;
    this.orderRepository = orderRepository;
  }
  public Order createOrder(Long userId, OrderRequest orderRequest) {
      throw new UnsupportedOperationException("Not supported yet.");
  }
}