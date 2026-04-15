import java.util.*;

// ---------------- STUDENT CLASS ----------------
class Student {
    int id;
    String name;
    int roomNo;

    Student(int id, String name, int roomNo) {
        this.id = id;
        this.name = name;
        this.roomNo = roomNo;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Room: " + roomNo);
    }
}

// ---------------- LAUNDRY CLASS ----------------
class Laundry {
    String slotTime;
    boolean isBooked;
    int bookedByStudentId;

    Laundry(String slotTime) {
        this.slotTime = slotTime;
        this.isBooked = false;
    }

    void bookSlot(int studentId) {
        if (!isBooked) {
            isBooked = true;
            bookedByStudentId = studentId;
            System.out.println("Slot booked successfully for Student ID: " + studentId);
        } else {
            System.out.println("Slot already booked!");
        }
    }

    void display() {
        if (isBooked) {
            System.out.println(slotTime + " -> Booked by Student ID: " + bookedByStudentId);
        } else {
            System.out.println(slotTime + " -> Available");
        }
    }
}

// ---------------- COMPLAINT CLASS ----------------
class Complaint {
    int id;
    int studentId;
    String message;

    Complaint(int id, int studentId, String message) {
        this.id = id;
        this.studentId = studentId;
        this.message = message;
    }

    void display() {
        System.out.println("Complaint ID: " + id +
                ", Student ID: " + studentId +
                ", Message: " + message);
    }
}

// ---------------- MAIN SYSTEM ----------------
public class MainSystem {
    static Scanner sc = new Scanner(System.in);

    static Student[] students = new Student[20];
    static Laundry[] slots = {
            new Laundry("9AM-10AM"),
            new Laundry("10AM-11AM"),
            new Laundry("11AM-12PM")
    };
    static Complaint[] complaints = new Complaint[20];

    static int studentCount = 0;
    static int complaintCount = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== HOSTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Book Laundry Slot");
            System.out.println("4. Add Complaint");
            System.out.println("5. View Complaints");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    bookLaundry();
                    break;
                case 4:
                    addComplaint();
                    break;
                case 5:
                    viewComplaints();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // -------- ADD STUDENT --------
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Check duplicate ID
        if (findStudent(id) != null) {
            System.out.println("Student with this ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room No: ");
        int roomNo = sc.nextInt();

        students[studentCount++] = new Student(id, name, roomNo);
        System.out.println("Student added successfully!");
    }

    // -------- VIEW STUDENTS --------
    static void viewStudents() {
        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            students[i].display();
        }
    }

    // -------- FIND STUDENT --------
    static Student findStudent(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].id == id) {
                return students[i];
            }
        }
        return null;
    }

    // -------- LAUNDRY BOOKING --------
    static void bookLaundry() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);
        if (s == null) {
            System.out.println("Student not found! Please register first.");
            return;
        }

        System.out.println("Available Slots:");
        for (int i = 0; i < slots.length; i++) {
            System.out.print((i + 1) + ". ");
            slots[i].display();
        }

        System.out.print("Choose slot: ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= slots.length) {
            slots[choice - 1].bookSlot(id);
        } else {
            System.out.println("Invalid slot!");
        }
    }

    // -------- ADD COMPLAINT --------
    static void addComplaint() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = findStudent(id);
        if (s == null) {
            System.out.println("Student not found! Please register first.");
            return;
        }

        System.out.print("Enter complaint: ");
        String msg = sc.nextLine();

        complaints[complaintCount++] =
                new Complaint(complaintCount + 1, id, msg);

        System.out.println("Complaint registered!");
    }

    // -------- VIEW COMPLAINTS --------
    static void viewComplaints() {
        if (complaintCount == 0) {
            System.out.println("No complaints yet!");
            return;
        }

        for (int i = 0; i < complaintCount; i++) {
            complaints[i].display();
        }
    }
}