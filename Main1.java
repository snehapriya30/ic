class Employee {
    int employeeId;
    String name, department;

    Employee(int id, String name, String department) {
        this.employeeId = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int teachingHours;

    TeachingStaff(int id, String name, String dept,
                  String subject, int hours) {
        super(id, name, dept);
        this.subject = subject;
        this.teachingHours = hours;
    }

    void calculateSalary() {
        System.out.println("Salary: " + teachingHours * 500);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        calculateSalary();
    }
}

class NonTeachingStaff extends Employee {
    String jobRole;
    int workingHours;

    NonTeachingStaff(int id, String name, String dept,
                     String role, int hours) {
        super(id, name, dept);
        this.jobRole = role;
        this.workingHours = hours;
    }

    void calculateSalary() {
        System.out.println("Salary: " + workingHours * 300);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        calculateSalary();
    }
}

public class Main1 {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(
            101, "Arun", "CSE", "Java", 40);

        NonTeachingStaff n = new NonTeachingStaff(
            102, "Kumar", "Admin", "Clerk", 40);

        t.display();
        System.out.println();
        n.display();
    }
}
