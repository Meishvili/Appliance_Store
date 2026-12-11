package ge.appliancestore.appliance_store.orders;

import ge.appliancestore.appliance_store.cart.Cart;
import ge.appliancestore.appliance_store.cart.CartItem;
import ge.appliancestore.appliance_store.cart.CartService;
import ge.appliancestore.appliance_store.catalog.ProductRepository;
import ge.appliancestore.appliance_store.orders.Order;
import ge.appliancestore.appliance_store.orders.OrderRepository;
import ge.appliancestore.appliance_store.orders.OrderRequest;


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

      if(cart.getItems().isEmpty()){
        throw new EmptyCartException();
      }
      BigDecimal total = BigDecimal.ZERO;
      for(CartItem item : cart.getItems()) {
        int updated = productRepository.decreaseStock(item.getProductId(), item.getQuantity());
        if(updated == 0){
          throw new InsufficientStockException(item.getProductId());
        }
        total = total.add(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));

      }

      Order order = new Order(userId,request.address(),OrderStatus.RECEIVED, total);
      return orderRepository.save(order);
  }
}