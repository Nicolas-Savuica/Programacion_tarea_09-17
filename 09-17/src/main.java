import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner nicoScan = new Scanner(System.in);
        boolean start = true;
        boolean found = false;

        ArrayList<Student> students = loadFromCSV();

        String StudentIDsc;

        do {
            System.out.println("Welcome to the CRUD program of Nicolator");

            System.out.println("What do you want to do?");

            System.out.println(" 1. Add student  \n 2. View all students \n 3. View student  \n 4. Remove student \n 5. Modify student \n 6. Exit and save \n 7. Exit without save  ");

            String response = nicoScan.nextLine();
            switch (response) {
                case "1":
                    System.out.print("Enter new student ID: ");
                    StudentIDsc = nicoScan.nextLine().trim();

                    if (StudentIDsc.isEmpty()) {
                        System.err.println("Student ID cannot be empty!");
                        System.out.println();
                        break;
                    }

                    boolean exists = false;
                    for (Student s : students) {

                        if (s.getStudentId().equals(StudentIDsc)) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                        System.err.println("Student ID already exists!");
                        System.out.println();
                        break;
                    }
                    System.out.print("Enter new Name: ");
                    String newNamesc = nicoScan.nextLine();
                    if (validateName(newNamesc)) break;

                    System.out.print("Enter new Surname: ");
                    String newSurnamesc = nicoScan.nextLine();
                    if (validateName(newSurnamesc)) break;

                    students.add(CreateStudent(newNamesc, newSurnamesc, StudentIDsc));

                    break;

                case "2":
                    System.out.println();
                    for (Student student : students) {
                        System.out.println(student);
                    }
                    System.out.println();

                    break;

                case "3":
                    System.out.print("Enter student ID to view: ");
                    StudentIDsc = nicoScan.nextLine();
                    if (StudentIDsc.isEmpty()) {
                        System.err.println("Student ID cannot be empty!");
                        System.out.println(" ");
                        break;
                    }
                    for (Student student : students) {
                        if (student.getStudentId().equals(StudentIDsc)) {
                            System.out.println(student);
                            System.out.println();
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Invalid student ID / Student not found");
                    }
                    found = false;

                    break;

                case "4":
                    System.out.print("Enter student ID to remove: ");
                    StudentIDsc = nicoScan.nextLine();
                    if (StudentIDsc.isEmpty()) {
                        System.err.println("Student ID cannot be empty!");
                        System.out.println(" ");
                        break;
                    }
                    int indexToRemove = -1;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getStudentId().equals(StudentIDsc)) {
                            indexToRemove = i;
                            found = true;
                        }
                    }

                    if (!found) {
                        System.err.println("Invalid student ID / Student not found");
                        System.out.println(" ");
                    } else {
                        students.remove(indexToRemove);
                        System.out.println("Student removed successfully");
                    }
                    found = false;
                    break;

                case "5":
                    System.out.print("Enter student ID to modify: ");
                    StudentIDsc = nicoScan.nextLine();
                    if (StudentIDsc.isEmpty()) {
                        System.err.println("Student ID cannot be empty!");
                        System.out.println(" ");
                        break;
                    }
                    for (Student studentf : students) {
                        if (studentf.getStudentId().equals(StudentIDsc)) {
                            System.out.println("Student ID: " + studentf.getStudentId() + " Found! \n What whould you like to modify?");
                            boolean changed = false;
                            do {
                                System.out.println(" 1. Name \n 2. Surname \n 3. exit");
                                switch (nicoScan.nextLine()) {

                                    case "1":
                                        System.out.print("Enter new name ");
                                        String newName = nicoScan.nextLine();
                                        if (validateName(newName)) break;
                                        studentf.setName(newName);
                                        break;

                                    case "2":
                                        System.out.print("Enter new surname ");
                                        String newSurname = nicoScan.nextLine();
                                        if (validateName(newSurname)) break;
                                        studentf.setLastname(newSurname);
                                        break;

                                    case "3":
                                        changed = true;
                                        break;
                                }
                            } while (!changed);

                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Invalid student ID / Student not found");
                    }
                    found = false;
                    break;

                case "6":
                    System.out.print("Thanks for using Nicolator's CRUD program ");
                    start = false;
                    saveToCSV(students);
                    break;

                case "7":
                    System.out.print("Thanks for using Nicolator's CRUD program ");
                    start = false;
                    break;

                default:
                    System.err.println("Invalid input \n ");
                    break;
            }
        } while (start);
        nicoScan.close();
    }

    public static Student CreateStudent(String name, String surname, String id) {

        return new Student(name, surname, id);
    }

    public static void saveToCSV(ArrayList<Student> students) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("students.csv"));

            writer.println("Name,Lastname,StudentID");

            for (Student student : students) {
                writer.println(student.toCSV());
            }

            writer.close();
            System.out.println("Students saved successfully!");

        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static ArrayList<Student> loadFromCSV() {
        ArrayList<Student> students = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader("students.csv"));
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                Student student = Student.fromCSV(line);
                if (student != null) {
                    students.add(student);
                }
            }

            reader.close();
            System.out.println("Students loaded successfully!");
            System.out.print("\n \n");

        } catch (Exception e) {
            System.err.println("No existing file found or error reading file");
            System.out.println(" ");

        }

        return students;
    }

    private static boolean validateName(String name) {
        if (name == null || name.trim().isEmpty()) {

            System.err.println("Name cannot be empty!");
            System.out.println(" ");
            return true;
        }
        if (name.length() < 2 || name.length() > 50) {

            System.err.println("Name must be between 2 and 50 characters.");
            System.out.println(" ");
            return true;
        }
        return false;
    }
}
