import java.util.ArrayList;

class Person {
    int id;
    String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    int age;

    Patient(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;
    String date;
    String time;
    double fee;

    static ArrayList<Appointment> appointments =
        new ArrayList<>();

    Appointment(Doctor d, Patient p, String date,
                String time, double fee) {
        doctor = d;
        patient = p;
        this.date = date;
        this.time = time;
        this.fee = fee;
    }

    void bookAppointment() {
        for (Appointment a : appointments) {
            if (a.doctor.id == doctor.id &&
                a.date.equals(date) &&
                a.time.equals(time)) {
                System.out.println("Appointment slot unavailable");
                return;
            }
        }

        appointments.add(this);
        System.out.println("Appointment booked successfully");
    }

    void display() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Specialization: " +doctor.specialization);
        System.out.println("Patient: " + patient.name);
        System.out.println("Patient Age: " + patient.age);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Consultation Fee: " + fee);
    }
}

public class Main5 {
    public static void main(String[] args) {
        Doctor d1 = new Doctor(101, "Arun", "Cardiology");
        Patient p1 = new Patient(201, "Priya", 22);
        Patient p2 = new Patient(202, "Rahul", 25);

        Appointment a1 = new Appointment(
            d1, p1, "10-12-2026", "10:00 AM", 500);

        Appointment a2 = new Appointment(
            d1, p2, "10-12-2026", "10:00 AM", 500);

        a1.bookAppointment();
        a1.display();

        a2.bookAppointment();
    }
}
