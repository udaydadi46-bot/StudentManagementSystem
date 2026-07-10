package com.sms;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Student by Name");
            System.out.println("7. Sort Students by Name");
            System.out.println("8. Sort Students by CGPA");
            System.out.println("9. Total Students");
            System.out.println("10. Display Topper");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Enter a number.");
                sc.next();
                continue;
            }
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    int id;
                    while (true) {
                        System.out.print("Enter Student ID: ");
                        id = sc.nextInt();
                        if (id <= 0) {
                            System.out.println("Student ID must be positive.");
                        }
                        else if (service.isIdExists(id)) {
                            System.out.println("Student ID already exists.");
                        }
                        else {
                            break;
                        }
                    }
                    sc.nextLine();
                    String name;

                    while (true) {
                        System.out.print("Enter Name: ");
                        name = sc.nextLine();
                        if (name.matches("[a-zA-Z ]+")) {
                            break;
                        }
                        System.out.println("Invalid Name! Enter only letters.");
                    }
                    int age;

                    while (true) {
                        System.out.print("Enter Age: ");
                        age = sc.nextInt();
                        sc.nextLine();
                        if (age >= 17 && age <= 30) {
                            break;
                        }
                        System.out.println("Age must be between 17 and 30.");
                    }
                    String gender;
                    while (true) {
                        System.out.print("Enter Gender (Male/Female/Other): ");
                        gender = sc.nextLine();
                        if (gender.equalsIgnoreCase("Male") ||
                                gender.equalsIgnoreCase("Female") ||
                                gender.equalsIgnoreCase("Other")) {
                            break;
                        }
                        System.out.println("Invalid Gender.");
                    }
                    String branch;
                    while (true) {
                        System.out.print("Enter Branch (CSE/ECE/EEE/MECH/CIVIL): ");
                        branch = sc.nextLine();
                        if (branch.equalsIgnoreCase("CSE") ||
                                branch.equalsIgnoreCase("ECE") ||
                                branch.equalsIgnoreCase("EEE") ||
                                branch.equalsIgnoreCase("MECH") ||
                                branch.equalsIgnoreCase("CIVIL")) {
                            break;
                        }
                        System.out.println("Invalid Branch.");
                    }
                    int year;
                    while (true) {
                        System.out.print("Enter Year (1-4): ");
                        year = sc.nextInt();
                        sc.nextLine();
                        if (year >= 1 && year <= 4) {
                            break;
                        }
                        System.out.println("Year should be between 1 and 4.");
                    }
                    String phone;
                    while (true) {
                        System.out.print("Enter Phone: ");
                        phone = sc.nextLine();
                        if (phone.matches("\\d{10}")) {
                            break;
                        }
                        System.out.println("Phone must contain exactly 10 digits.");
                    }
                    String email;
                    while (true) {
                        System.out.print("Enter Email: ");
                        email = sc.nextLine();
                        if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                            break;
                        }
                        System.out.println("Invalid Email.");
                    }
                    double cgpa;
                    while (true) {
                        System.out.print("Enter CGPA: ");
                        cgpa = sc.nextDouble();
                        sc.nextLine();
                        if (cgpa >= 0 && cgpa <= 10) {
                            break;
                        }
                        System.out.println("CGPA must be between 0 and 10.");
                    }
                    Student student = new Student(id, name, age, gender,
                            branch, year, phone, email, cgpa);
                    service.addStudent(student);
                    break;
                case 2:
                    service.viewStudents();
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    service.searchStudent(searchId);
                    break;
                case 4:
                    System.out.print("Enter Student ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    String newName;
                    while (true) {
                        System.out.print("Enter New Name: ");
                        newName = sc.nextLine();
                        if (newName.matches("[a-zA-Z ]+"))
                            break;
                        System.out.println("Invalid Name! Enter only letters.");
                    }
                    int newAge;
                    while (true) {
                        System.out.print("Enter New Age: ");
                        newAge = sc.nextInt();
                        sc.nextLine();
                        if (newAge >= 17 && newAge <= 30)
                            break;
                        System.out.println("Age must be between 17 and 30.");
                    }
                    String newGender;
                    while (true) {
                        System.out.print("Enter New Gender (Male/Female/Other): ");
                        newGender = sc.nextLine();
                        if (newGender.equalsIgnoreCase("Male") ||
                                newGender.equalsIgnoreCase("Female") ||
                                newGender.equalsIgnoreCase("Other"))
                            break;
                        System.out.println("Invalid Gender.");
                    }
                    String newBranch;
                    while (true) {
                        System.out.print("Enter New Branch (CSE/ECE/EEE/MECH/CIVIL): ");
                        newBranch = sc.nextLine();
                        if (newBranch.equalsIgnoreCase("CSE") ||
                                newBranch.equalsIgnoreCase("ECE") ||
                                newBranch.equalsIgnoreCase("EEE") ||
                                newBranch.equalsIgnoreCase("MECH") ||
                                newBranch.equalsIgnoreCase("CIVIL"))
                            break;
                        System.out.println("Invalid Branch.");
                    }
                    int newYear;
                    while (true) {
                        System.out.print("Enter New Year (1-4): ");
                        newYear = sc.nextInt();
                        sc.nextLine();
                        if (newYear >= 1 && newYear <= 4)
                            break;
                        System.out.println("Year should be between 1 and 4.");
                    }
                    String newPhone;
                    while (true) {
                        System.out.print("Enter New Phone: ");
                        newPhone = sc.nextLine();
                        if (newPhone.matches("\\d{10}"))
                            break;
                        System.out.println("Phone must contain exactly 10 digits.");
                    }
                    String newEmail;
                    while (true) {
                        System.out.print("Enter New Email: ");
                        newEmail = sc.nextLine();
                        if (newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
                            break;
                        System.out.println("Invalid Email.");
                    }
                    double newCgpa;
                    while (true) {
                        System.out.print("Enter New CGPA: ");
                        newCgpa = sc.nextDouble();
                        sc.nextLine();
                        if (newCgpa >= 0 && newCgpa <= 10)
                            break;
                        System.out.println("CGPA must be between 0 and 10.");
                    }
                    service.updateStudent(updateId, newName, newAge,
                            newGender, newBranch,
                            newYear, newPhone,
                            newEmail, newCgpa);
                    break;
                case 5:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();
                    service.deleteStudent(deleteId);
                    break;
                case 6:
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();
                    service.searchStudentByName(searchName);
                    break;
                case 7:
                    service.sortByName();
                    break;
                case 8:
                    service.sortByCgpa();
                    break;
                case 9:
                    service.totalStudents();
                    break;
                case 10:
                    service.displayTopper();
                    break;
                case 11:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}