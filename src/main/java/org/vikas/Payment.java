package org.vikas;

import jakarta.persistence.*;

@Entity
@Table(name = "payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double amount;
    private String status; // e.g., PENDING, COMPLETED

    @ManyToOne
    @JoinColumn(name = "membership_id")
    private Membership membership;

    // Constructors, Getters and Setters
    public Payment() {}

    public Payment(double amount, String status, Membership membership) {
        this.amount = amount;
        this.status = status;
        this.membership = membership;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}
