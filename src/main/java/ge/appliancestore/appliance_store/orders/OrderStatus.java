package ge.appliancestore.appliance_store.orders;

public enum OrderStatus {
        RECEIVED, SHIPPED, DELIVERED;

        public boolean canTransitionTo(OrderStatus next) {
            return switch (this){
              case RECEIVED ->  next == SHIPPED;
              case SHIPPED ->  next == DELIVERED;
              case DELIVERED ->  false;
            };
        }
}
