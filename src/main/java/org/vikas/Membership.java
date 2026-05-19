package org.vikas;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "membership")
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate startDate;
    private LocalDate endDate;
    private int durationMonths;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @OneToMany(mappedBy = "membership", cascade = CascadeType.ALL)
    private List<Payment> payments;

    // Constructors, Getters and Setters
    public Membership() {}

    public Membership(LocalDate startDate, LocalDate endDate, int durationMonths, Member member) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.durationMonths = durationMonths;
        this.member = member;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = durationMonths; }

    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }

    public List<Payment> getPayments() { return payments; }
    public void setPayments(List<Payment> payments) { this.payments = payments; }
}
