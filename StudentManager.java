import java.io.*;
import java.util.*;

public class StudentManager {

    static class Student {
        int roll;
        String name;
        double marks;

        Student(int roll, String name, double marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }

        String grade() {
            if (marks >= 75) return "A";
            if (marks >= 60) return "B";
            if (marks >= 40) return "C";
            return "F";
        }

        public String toString() {
            return roll + " | " + name + " | " + marks + " | Grade " + grade();
        }
    }

    static final String FILE = "students.csv";
    static List<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        load();
        while (true) {
            System.out.println("\n1.Add  2.View  3.Search  4.Delete  5.Topper  6.Exit");
            String choice = ask("Choice: ");
            try {
                switch (choice) {
                    case "1": add(); break;
                    case "2": view(); break;
                    case "3": search(); break;
                    case "4": delete(); break;
                    case "5": topper(); break;
                    case "6": return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static String ask(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static Student find(int roll) {
        for (Student s : students) {
            if (s.roll == roll) return s;
        }
        return null;
    }

    static void add() {
        int roll = Integer.parseInt(ask("Roll no: "));
        if (find(roll) != null) {
            System.out.println("Roll number already exists.");
            return;
        }
        String name = ask("Name: ");
        double marks = Double.parseDouble(ask("Marks (0-100): "));
        if (name.isEmpty() || name.contains(",") || !(marks >= 0 && marks <= 100)) {
            System.out.println("Invalid name or marks.");
            return;
        }
        students.add(new Student(roll, name, marks));
        save();
        System.out.println("Student added.");
    }

    static void view() {
        if (students.isEmpty()) System.out.println("No records.");
        for (Student s : students) System.out.println(s);
    }

    static void search() {
        Student s = find(Integer.parseInt(ask("Roll no: ")));
        System.out.println(s == null ? "Not found." : s.toString());
    }

    static void delete() {
        Student s = find(Integer.parseInt(ask("Roll no: ")));
        if (s == null) {
            System.out.println("Not found.");
            return;
        }
        students.remove(s);
        save();
        System.out.println("Deleted.");
    }

    static void topper() {
        if (students.isEmpty()) {
            System.out.println("No records.");
            return;
        }
        Student best = Collections.max(students, Comparator.comparingDouble(s -> s.marks));
        System.out.println("Topper: " + best);
    }

    static void save() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE))) {
            for (Student s : students) out.println(s.roll + "," + s.name + "," + s.marks);
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    static void load() {
        File file = new File(FILE);
        if (!file.exists()) return;
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split(",");
                students.add(new Student(Integer.parseInt(p[0]), p[1], Double.parseDouble(p[2])));
            }
        } catch (IOException e) {
            System.out.println("Could not load: " + e.getMessage());
        }
    }
}
