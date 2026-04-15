import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    int attendance;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.attendance = 0;
    }

    void markAttendance(boolean present) {
        if (present) {
            attendance++;
        }
    }

    public String toString() {
        return id + "," + name + "," + attendance;
    }
}

public class AttendanceSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n--- Attendance Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. Save & Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    markAttendance();
                    break;
                case 3:
                    viewAttendance();
                    break;
                case 4:
                    saveToFile();
                    System.out.println("Data saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }

    static void markAttendance() {
        for (Student s : students) {
            System.out.print("Is " + s.name + " present? (y/n): ");
            char ch = sc.next().charAt(0);

            if (ch == 'y' || ch == 'Y') {
                s.markAttendance(true);
            }
        }
        System.out.println("Attendance marked!");
    }

    static void viewAttendance() {
        System.out.println("\nID\tName\tAttendance");
        for (Student s : students) {
            System.out.println(s.id + "\t" + s.name + "\t" + s.attendance);
        }
    }

    static void saveToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("attendance.txt"));
            for (Student s : students) {
                bw.write(s.toString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    static void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("attendance.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int attendance = Integer.parseInt(data[2]);

                Student s = new Student(id, name);
                s.attendance = attendance;
                students.add(s);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }
}
