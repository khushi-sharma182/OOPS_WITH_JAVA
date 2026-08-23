import java.util.Scanner;

class InvalidMarksException extends Exception {
    InvalidMarksException(String msg) {
        super(msg);
    }
}
class InvalidNameException extends Exception {
    InvalidNameException(String msg) {
        super(msg);
    }
}
class Address {
    int plotNo;
    String streetName;
    String state;
    Address(int plotNo, String streetName, String state) {
        this.plotNo = plotNo;
        this.streetName = streetName;
        this.state = state;
    }
    void display() {
        System.out.println("Address: " + plotNo + ", "
                + streetName + ", " + state);
    }
}
class Student {
    int rollNo;
    String name;
    double marks;
    String cName = "GL Bajaj";
    Address address;
    Student(int rollNo, String name, double marks, Address address)
            throws InvalidMarksException, InvalidNameException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid Marks!");
        }
        if (name == null || name.isEmpty()) {
            throw new InvalidNameException("Invalid Name!");
        }
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.address = address;
    }
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("College: " + cName);
        address.display();
        System.out.println("--------------------");
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Student[] arr = new Student[5];
            // Input for 5 students
            for (int i = 0; i < 5; i++) {
                System.out.println("\nEnter details of Student " + (i + 1));
                System.out.print("Roll No: ");
                int rollNo = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                System.out.print("Plot No: ");
                int plotNo = sc.nextInt();
                sc.nextLine();
                System.out.print("Street Name: ");
                String streetName = sc.nextLine();
                System.out.print("State: ");
                String state = sc.nextLine();
                Address address =
                       new Address(plotNo, streetName, state);
                arr[i] =  new Student(rollNo, name, marks, address);
            }
            System.out.println("\nStudents Before Sorting:");
            for (int i = 0; i < arr.length; i++) {
                arr[i].display();
            }
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i].marks > arr[j].marks) {
                        Student temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
            System.out.println("\nStudents After Sorting:");
            for (int i = 0; i < arr.length; i++) {
                arr[i].display();
            }
        } catch (InvalidMarksException | InvalidNameException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
