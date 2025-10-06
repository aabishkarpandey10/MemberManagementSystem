package mms;

import java.io.Serializable;

public class Member implements Serializable {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String fitnessGoal;
    private boolean achievedGoal;
    private double monthlyFee;

    public Member(String id, String name, String email, String phone, String fitnessGoal, boolean achievedGoal, double monthlyFee) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.fitnessGoal = fitnessGoal;
        this.achievedGoal = achievedGoal;
        this.monthlyFee = monthlyFee;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getFitnessGoal() { return fitnessGoal; }
    public boolean isAchievedGoal() { return achievedGoal; }
    public double getMonthlyFee() { return monthlyFee; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setFitnessGoal(String fitnessGoal) { this.fitnessGoal = fitnessGoal; }
    public void setAchievedGoal(boolean achievedGoal) { this.achievedGoal = achievedGoal; }
    public void setMonthlyFee(double monthlyFee) { this.monthlyFee = monthlyFee; }

    @Override
    public String toString() {
        return String.format("ID: %s, Name: %s, Email: %s, Phone: %s, Goal: %s, Achieved: %s, Fee: %.2f",
                id, name, email, phone, fitnessGoal, achievedGoal ? "Yes" : "No", monthlyFee);
    }
}
