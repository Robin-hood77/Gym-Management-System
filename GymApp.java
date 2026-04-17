import java.util.Scanner;

class Person {
    String name;
    int age;

    Person() {
        name = "Unknown";
        age = 0;
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + " Age: " + age);
    }
}

class Member extends Person {
    static int memberCount = 0;

    int memberId;
    String plan;

    static {
        System.out.println("Gym System Initialized");
    }

    Member(String name, int age, int memberId, String plan) {
        super(name, age);
        this.memberId = memberId;
        this.plan = plan;
        memberCount++;
    }

    Member(String name) {
        this(name, 18, 0, "Basic");
    }

    Member(Member m) {
        this(m.name, m.age, m.memberId, m.plan);
    }

    void calculateFee(int months) {
        System.out.println("Fee: " + (months * 1000));
    }

    void calculateFee(int months, double discount) {
        System.out.println("Fee after discount: " + (months * 1000 - discount));
    }

    void display() {
        super.display();
        System.out.println("Member ID: " + memberId + " Plan: " + plan);
    }
}

class PremiumMember extends Member {
    double trainerFee;

    PremiumMember(String name, int age, int id, String plan, double fee) {
        super(name, age, id, plan);
        this.trainerFee = fee;
    }

    void display() {
        super.display();
        System.out.println("Trainer Fee: " + trainerFee);
    }
}

class Trainer extends Person {
    String specialization;

    Trainer(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}

public class GymApp {

    final int gymCode = 123;

    final void rules() {
        System.out.println("No cheating workouts");
    }

    // 🔥 METHOD TO DISPLAY AVAILABLE PLANS
    static String getPlan(Scanner sc) {
        System.out.println("\nAvailable Plans:");
        System.out.println("1. Basic  - ₹1000/month");
        System.out.println("2. Gold   - ₹2000/month");
        System.out.println("3. Platinum - ₹3000/month");

        System.out.print("Enter choice (1-3): ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1: return "Basic";
            case 2: return "Gold";
            case 3: return "Platinum";
            default:
                System.out.println("Invalid choice, default Basic assigned");
                return "Basic";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Gym Management System ===");

        // MEMBER INPUT
        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();

        String plan = getPlan(sc);

        Member m1 = new Member(name, age, id, plan);

        // PREMIUM MEMBER INPUT
        System.out.print("\nEnter Premium Member Name: ");
        String pname = sc.nextLine();

        System.out.print("Enter Age: ");
        int page = sc.nextInt();

        System.out.print("Enter Member ID: ");
        int pid = sc.nextInt();

        String pplan = getPlan(sc);

        System.out.print("Enter Trainer Fee: ");
        double fee = sc.nextDouble();
        sc.nextLine();

        PremiumMember pm = new PremiumMember(pname, page, pid, pplan, fee);

        // TRAINER INPUT
        System.out.print("\nEnter Trainer Name: ");
        String tname = sc.nextLine();

        System.out.print("Enter Age: ");
        int tage = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Specialization: ");
        String spec = sc.nextLine();

        Trainer t1 = new Trainer(tname, tage, spec);

        // OUTPUT
        System.out.println("\n--- DETAILS ---");
        m1.display();
        pm.display();
        t1.display();

        // FEE CALCULATION
        System.out.print("\nEnter months: ");
        int months = sc.nextInt();

        m1.calculateFee(months);
        m1.calculateFee(months, 500);

        // RUNTIME POLYMORPHISM
        Person p;
        p = m1;
        p.display();

        p = t1;
        p.display();

        // STATIC VARIABLE
        System.out.println("\nTotal Members: " + Member.memberCount);

        sc.close();
    }
}