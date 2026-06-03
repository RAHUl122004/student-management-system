package com.sms;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        while(true) {

            System.out.println();

            System.out.println("1. Add Student");

            System.out.println("2. View Students");

            System.out.println("3. Update Student");

            System.out.println("4. Delete Student");

            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter ID: ");

                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");

                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");

                    int marks = sc.nextInt();

                    dao.addStudent(
                            id,
                            name,
                            marks
                    );

                    dao.viewStudents();

                    break;

                case 2:

                    dao.viewStudents();

                    break;

                case 3:

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int updateId = sc.nextInt();

                    System.out.print(
                            "Enter New Marks: "
                    );

                    int newMarks = sc.nextInt();

                    dao.updateStudent(
                            updateId,
                            newMarks
                    );

                    dao.viewStudents();

                    break;

                case 4:

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId);

                    dao.viewStudents();

                    break;

                case 5:

                    System.out.println(
                            "Exiting..."
                    );

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}