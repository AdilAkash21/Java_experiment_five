import java.util.*;

public class StudentManagement {


    // Custom Checked Exception
  
    static class InvalidGpaException extends Exception {
        public InvalidGpaException(String message) {
            super(message);
        }
    }

    // Student Class

    static class Student {
        private String name;
        private int age;
        private double gpa;

        public Student(String name, int age, double gpa) throws InvalidGpaException {
            this.name = name;
            this.age = age;
            setGpa(gpa);  // validate using setter
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public double getGpa() { return gpa; }

        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }

        public void setGpa(double gpa) throws InvalidGpaException {
            if (gpa < 0.0 || gpa > 4.0) {
                throw new InvalidGpaException("GPA must be between 0.0 and 4.0");
            }
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + ", gpa=" + gpa + "}";
        }
    }

    // Main Program

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for student " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();

            // GPA input with custom exception
            
            double gpa = 0.0;
            while (true) {
                try {
                    System.out.print("GPA (0.0 - 4.0): ");
                    gpa = sc.nextDouble();
                    students[i] = new Student(name, age, gpa); // validation inside Student
                    break;  // success
                } catch (InvalidGpaException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (InputMismatchException e) {
                    System.out.println("Please enter a valid number.");
                    sc.nextLine(); // clear invalid input
                }
            }
            sc.nextLine(); // clear newline
        }

        // Display Students

        System.out.println("\n--- Student List ---");
        for (Student s : students) System.out.println(s);

        // Average GPA

        double sum = 0;
        for (Student s : students) sum += s.getGpa();
        System.out.println("\nAverage GPA: " + (sum / n));

        // Top student

        Student top = students[0];
        for (Student s : students) {
            if (s.getGpa() > top.getGpa()) top = s;
        }
        System.out.println("Highest GPA: " + top);

        // Sort ascending

        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa));
        System.out.println("\nStudents sorted by GPA (ascending):");
        for (Student s : students) System.out.println(s);

        // Sort descending

        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa).reversed());
        System.out.println("\nStudents sorted by GPA (descending):");
        for (Student s : students) System.out.println(s);

        sc.close();
    }
}
