package mms;

// Fee.java
public class Fee {
    private String month; // e.g., "September 2025"
    private double amount;
    private boolean paid;

    public Fee(String month, double amount, boolean paid) {
        this.month = month;
        this.amount = amount;
        this.paid = paid;
    }

    // Getters and Setters
    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    @Override
    public String toString() {
        return String.format("Fee{Month='%s', Amount=%.2f, Paid=%s}", month, amount, paid);
    }
}