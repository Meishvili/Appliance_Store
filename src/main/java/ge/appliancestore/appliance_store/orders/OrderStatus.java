package ge.appliancestore.appliance_store.orders;

public enum OrderStatus {
        RECEIVED, SHIPPED, DELIVERED;

        public boolean canTransitionTo(OrderStatus next) {
            return next == SHIPPED || next == DELIVERED;
        }
}
