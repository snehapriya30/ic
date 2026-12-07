import java.util.ArrayList;

class Employee {
    int employeeId;
    String name;

    Employee(int id, String name) {
        employeeId = id;
        this.name = name;
    }
}

class Project {
    String projectName;
    int duration;
    String status;

    Project(String name, int duration, String status) {
        projectName = name;
        this.duration = duration;
        this.status = status;
    }
}

class Team {
    Project project;
    ArrayList<Employee> members = new ArrayList<>();

    Team(Project project) {
        this.project = project;
    }

    void assignEmployee(Employee employee) {
        for (Employee e : members) {
            if (e.employeeId == employee.employeeId) {
                System.out.println("Employee already allocated");
                return;
            }
        }

        members.add(employee);
        System.out.println(employee.name + " allocated successfully");
    }

    void displayReport() {
        System.out.println("\nProject Name: " + project.projectName);
        System.out.println("Duration: " + project.duration + " months");
        System.out.println("Status: " + project.status);

        System.out.println("Team Members:");

        for (Employee e : members) {
            System.out.println(e.employeeId + " - " + e.name);
        }
    }
}

class ProjectManager extends Employee {

    ProjectManager(int id, String name) {
        super(id, name);
    }

    void manageProject(Team team) {
        System.out.println("Project Manager: " + name);
        team.displayReport();
    }
}

public class Main10{
    public static void main(String[] args) {

        Project p = new Project("Banking Application", 6, "Ongoing");

        Team team = new Team(p);

        Employee e1 = new Employee(101, "Priya");
        Employee e2 = new Employee(102, "Rahul");
        Employee e3 = new Employee(103, "Arun");

        team.assignEmployee(e1);
        team.assignEmployee(e2);
        team.assignEmployee(e3);
        team.assignEmployee(e1);

        ProjectManager manager =
            new ProjectManager(501, "Kumar");

        manager.manageProject(team);
    }
}
