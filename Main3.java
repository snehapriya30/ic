abstract class Attendance {

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Working Hours: " +calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {
    double loginTime, logoutTime;

    OfficeAttendance(double login, double logout) {
        loginTime = login;
        logoutTime = logout;
    }

    @Override
    double calculateWorkingHours() {
        return logoutTime - loginTime;
    }
}

class RemoteAttendance extends Attendance {
    double morningHours, eveningHours;

    RemoteAttendance(double morning, double evening) {
        morningHours = morning;
        eveningHours = evening;
    }

    @Override
    double calculateWorkingHours() {
        return morningHours + eveningHours;
    }
}

public class Main3 {
    public static void main(String[] args) {
        Attendance a1 = new OfficeAttendance(9, 17);
        Attendance a2 = new RemoteAttendance(4, 3);

        System.out.println("Office Attendance:");
        a1.displayAttendance();

        System.out.println("Remote Attendance:");
        a2.displayAttendance();
    }
}
