package org.vikas;



import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Initialize database with some dummy data
        initializeData();

        // Run the 10 HQL Queries
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            System.out.println("=========================================");
            System.out.println("       RUNNING 10 HQL QUERIES            ");
            System.out.println("=========================================");

            // Query 1: Get all trainers
            System.out.println("\n1. Get all trainers");
            Query<Trainer> q1 = session.createQuery("FROM Trainer", Trainer.class);
            q1.getResultList().forEach(t -> System.out.println("Trainer: " + t.getName()));

            // Query 2: Get all members
            System.out.println("\n2. Get all members");
            Query<Member> q2 = session.createQuery("FROM Member", Member.class);
            q2.getResultList().forEach(m -> System.out.println("Member: " + m.getName() + ", Active: " + m.isActive()));

            // Query 3: Get advanced workout plans
            System.out.println("\n3. Get advanced workout plans");
            Query<WorkoutPlan> q3 = session.createQuery("FROM WorkoutPlan WHERE difficulty = 'Advanced'", WorkoutPlan.class);
            q3.getResultList().forEach(w -> System.out.println("Workout Plan: " + w.getName()));

            // Query 4: Memberships longer than 6 months
            System.out.println("\n4. Memberships longer than 6 months");
            Query<Membership> q4 = session.createQuery("FROM Membership m WHERE m.durationMonths > 6", Membership.class);
            q4.getResultList().forEach(m -> System.out.println("Membership ID: " + m.getId() + ", Duration: " + m.getDurationMonths()));

            // Query 5: Get pending payments
            System.out.println("\n5. Get pending payments");
            Query<Payment> q5 = session.createQuery("FROM Payment p WHERE p.status = 'PENDING'", Payment.class);
            q5.getResultList().forEach(p -> System.out.println("Payment ID: " + p.getId() + ", Amount: " + p.getAmount()));

            // Query 6: Get all active members
            System.out.println("\n6. Get all active members");
            Query<Member> q6 = session.createQuery("SELECT m FROM Member m WHERE m.active = true", Member.class);
            q6.getResultList().forEach(m -> System.out.println("Active Member: " + m.getName()));

            // Query 7: Get trainer names and their member count
            System.out.println("\n7. Get trainer names and their member count");
            Query<Object[]> q7 = session.createQuery("SELECT t.name, size(t.members) FROM Trainer t", Object[].class);
            q7.getResultList().forEach(arr -> System.out.println("Trainer: " + arr[0] + " -> Members Count: " + arr[1]));

            // Query 8: Members for a specific trainer (e.g., 'Arnold')
            System.out.println("\n8. Members for Trainer 'Arnold'");
            Query<Member> q8 = session.createQuery("SELECT m FROM Member m JOIN m.trainer t WHERE t.name = 'Arnold'", Member.class);
            q8.getResultList().forEach(m -> System.out.println("Member: " + m.getName()));

            // Query 9: Total revenue from completed payments
            System.out.println("\n9. Total revenue from completed payments");
            Query<Double> q9 = session.createQuery("SELECT SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED'", Double.class);
            Double totalRevenue = q9.uniqueResult();
            System.out.println("Total Revenue: " + (totalRevenue != null ? totalRevenue : 0.0));

            // Query 10: Number of members per workout plan
            System.out.println("\n10. Number of members per workout plan");
            Query<Object[]> q10 = session.createQuery("SELECT w.name, size(w.members) FROM WorkoutPlan w", Object[].class);
            q10.getResultList().forEach(arr -> System.out.println("Workout Plan: " + arr[0] + " -> Members: " + arr[1]));

            System.out.println("=========================================");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static void initializeData() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Clear existing data (optional, for clean run)
            // session.createMutationQuery("DELETE FROM Payment").executeUpdate();
            // session.createMutationQuery("DELETE FROM Membership").executeUpdate();
            // session.createMutationQuery("DELETE FROM Member").executeUpdate();
            // session.createMutationQuery("DELETE FROM WorkoutPlan").executeUpdate();
            // session.createMutationQuery("DELETE FROM Trainer").executeUpdate();

            // Check if data already exists
            Long count = session.createQuery("SELECT COUNT(t) FROM Trainer t", Long.class).uniqueResult();
            if (count != null && count > 0) {
                System.out.println("Data already exists. Skipping initialization.");
                transaction.commit();
                return;
            }

            // Create Trainers
            Trainer t1 = new Trainer("Arnold");
            Trainer t2 = new Trainer("Jay");
            session.persist(t1);
            session.persist(t2);

            // Create Workout Plans
            WorkoutPlan wp1 = new WorkoutPlan("Bulking Phase 1", "Advanced", t1);
            WorkoutPlan wp2 = new WorkoutPlan("Beginner Weight Loss", "Beginner", t2);
            session.persist(wp1);
            session.persist(wp2);

            // Create Members
            Member m1 = new Member("John Doe", true, t1, wp1);
            Member m2 = new Member("Jane Smith", true, t2, wp2);
            Member m3 = new Member("Bob Brown", false, t1, wp1);
            session.persist(m1);
            session.persist(m2);
            session.persist(m3);

            // Create Memberships
            Membership ms1 = new Membership(LocalDate.now().minusMonths(1), LocalDate.now().plusMonths(11), 12, m1);
            Membership ms2 = new Membership(LocalDate.now(), LocalDate.now().plusMonths(6), 6, m2);
            session.persist(ms1);
            session.persist(ms2);

            // Create Payments
            Payment p1 = new Payment(100.0, "COMPLETED", ms1);
            Payment p2 = new Payment(50.0, "PENDING", ms2);
            Payment p3 = new Payment(100.0, "COMPLETED", ms1);
            session.persist(p1);
            session.persist(p2);
            session.persist(p3);

            transaction.commit();
            System.out.println("Data initialized successfully!");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}
