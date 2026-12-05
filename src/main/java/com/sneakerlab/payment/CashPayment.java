package com.sneakerlab.payment;

public class CashPayment implements IPaymentMethod {

    @Override
    public boolean pay(double amount) {
        return IPaymentMethod.isValidAmount(amount);
    }
}