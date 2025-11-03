package com.Dealer;

public class SalesContract extends Contract {
    private double salesTax;
    private int recordingFee;
    private int processingFee;
    private boolean wantinFinance;

    public SalesContract(String date, String customerName, String customerEmail, boolean vehicleSold) {
        super(date, customerName, customerEmail, vehicleSold);
    }
}
