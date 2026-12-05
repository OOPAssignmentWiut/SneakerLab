package com.sneakerlab.payment;

public class CardPayment implements IPaymentMethod {

    private static final double CARD_LIMIT = 1000.0;

    @Override
    public boolean pay(double amount) {
        return IPaymentMethod.isValidAmount(amount) && amount <= CARD_LIMIT;
    }
}