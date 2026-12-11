package ge.appliancestore.appliance_store.orders;

import ge.appliancestore.appliance_store.cart.Cart;
import ge.appliancestore.appliance_store.cart.CartItem;
import ge.appliancestore.appliance_store.cart.CartService;
import ge.appliancestore.appliance_store.catalog.ProductRepository;
import ge.appliancestore.appliance_store.payment.PaymentMethod;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
       @Mock CartService cartService;
       @Mock ProductRepository productRepository;
       @Mock OrderRepository orderRepository;
       @InjectMocks OrderService orderService;

       @Test void createOrder_validCart_returnReceiveOrder() {

         //Arrange
         CartItem item = new CartItem(1L, 1, new BigDecimal("500"));
         when(cartService.getCart(10L)).thenReturn(new Cart(List.of(item)));
         when(productRepository.decreaseStock(1L,1)).thenReturn(1);
         when(orderRepository.save(any())).thenAnswer(i->i.getArgument(0));

         //Act
         Order order = orderService.createOrder(10L, new OrderRequest("Tbilisi", PaymentMethod.CARD));

         //Assert
         assertEquals(OrderStatus.RECEIVED,order.getStatus());

       }

       @Test void createOrder_emptyCart_throwsAndSavingNothing() {
       //Arrange
         when(cartService.getCart(10L)).thenReturn(new Cart(List.of()));

       //Act+Assert
       assertThrows(EmptyCartException.class, ()-> {orderService.createOrder(10L, new OrderRequest("Tbilisi",
           PaymentMethod.CASH));});
       verify(orderRepository, never()).save(any());

       }
       @Test void createOrder_StockIsNot_Available() {
         CartItem item = new CartItem(1L, 4, new BigDecimal("500"));
         //Arrange
         when(cartService.getCart(10L)).thenReturn(new Cart(List.of(item)));
         when(productRepository.decreaseStock(1L,4)).thenReturn(0);

         // Act + Assert
         assertThrows(InsufficientStockException.class, ()-> {orderService.createOrder(10L, new OrderRequest("Tbilisi", PaymentMethod.CASH));});
          verify(orderRepository, never()).save(any());
       }

       @Test void createOrder_productInStock_isEqual() {
         CartItem item = new CartItem(1L, 4, new BigDecimal("500"));
         when(cartService.getCart(10L)).thenReturn(new Cart(List.of(item)));
         when(productRepository.decreaseStock(1L,4)).thenReturn(1);
         when(orderRepository.save(any())).thenAnswer(i->i.getArgument(0));
         Order order = orderService.createOrder(10L, new OrderRequest("Tbilisi", PaymentMethod.CARD));

         assertEquals(OrderStatus.RECEIVED,order.getStatus());
         verify(productRepository).decreaseStock(1L,4);
       }

       @Test void createOrder_checkTotalPrice() {
         CartItem item = new CartItem(1L, 4, new BigDecimal("500"));
         CartItem item2 = new CartItem(1L, 4, new BigDecimal("200"));
         when(cartService.getCart(10L)).thenReturn(new Cart(List.of(item,item2)));
         when(productRepository.decreaseStock(anyLong(),anyInt())).thenReturn(1);
         when(orderRepository.save(any())).thenAnswer(i->i.getArgument(0));

         Order order = orderService.createOrder(10L,new OrderRequest("Tbilis",PaymentMethod.CASH));
         assertEquals(0,new BigDecimal("2800").compareTo(order.getTotal()));
       }

}
