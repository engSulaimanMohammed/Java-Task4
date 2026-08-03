import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class AdvancedArrayListStudentManagementSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Create ArrayList to store student names
        ArrayList<String> students = new ArrayList<>();

        // Add 10 student names
        students.add("Ali");
        students.add("Sara");
        students.add("Omar");
        students.add("Mohammed");
        students.add("Said");
        students.add("Nawaf");
        students.add("Azoz");
        students.add("Maryam");
        students.add("ALMajed");
        students.add("Sulaiman\n");

        // Display total number of students
        IO.println("Total Students Number :" + students.size());

        // Display all students with their indexes
        IO.println("All elements Names :");
        for (int i = 0 ; i < students.size(); i++) {
            System.out.println("Student " + i + " : " + students.get(i));
        }


        //Add a student at the end of the list
        IO.print("Enter New Student Name: ");
        String StudentName = input.nextLine();
        students.add(StudentName);
        System.out.println("Student added successfully.");


        // Add a student name with specific position
        IO.print("Enter position Number: ");
        int position = input.nextInt();
        input.nextLine();

        IO.print("Enter Student Name:");
        String NewStudent = input.nextLine();
        students.add(position,NewStudent);
        System.out.println("Student added successfully.");


        // Display the updated list
        System.out.println("Updated Student List:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println("Student " + i + ": " + students.get(i));
        }


        // Search student
        System.out.print("Enter student name to search: ");
        String searchName = input.nextLine();

        if (students.contains(searchName)) {
            System.out.println("Student found.");
            System.out.println("Student index: " + students.indexOf(searchName));
        } else {
            System.out.println("Student not found.");
        }

        // Remove student by name
        System.out.print("Enter student name to remove: ");
        String removeName = input.nextLine();

        students.remove(removeName);

        System.out.println("Student List:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println("Student " + i + ": " + students.get(i));
        }

        // Remove student by index
        System.out.print("Enter index to remove: ");
        int removeIndex = input.nextInt();

        students.remove(removeIndex);

        // Display list after removing
        System.out.println("Student List:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println("Student " + i + ": " + students.get(i));
        }

        // Student list analysis
        System.out.println("Total Students: " + students.size());
        System.out.println("Is List Empty? " + students.isEmpty());
        System.out.println("First Student: " + students.get(0));
        System.out.println("Last Student: " + students.get(students.size() - 1));

        // Create a copy of the list
        ArrayList<String> sortedStudents = new ArrayList<String>(students);

        // Sort the copied list
        Collections.sort(sortedStudents);

        // Display original list
        System.out.println("Original List:");
        System.out.println(students);

        // Display sorted list
        System.out.println("Sorted List:");
        System.out.println(sortedStudents);

        input.close();
    }
}

