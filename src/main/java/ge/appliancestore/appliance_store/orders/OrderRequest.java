package ge.appliancestore.appliance_store.orders;

import ge.appliancestore.appliance_store.payment.PaymentMethod;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record OrderRequest(@NotBlank String address, @NotNull PaymentMethod paymentMethod) {
}
