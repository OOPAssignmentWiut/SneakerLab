package com.sneakerlab.payment;

public interface IPaymentMethod {

    boolean pay(double amount);

    static boolean isValidAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }
}
