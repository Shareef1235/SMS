package Main;

import java.util.Scanner;

import service.StudentService;
import model.admin;
import model.NormalUser;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        int choice;

        do {

            System.out.println("\n******** Login Menu ********");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");

            System.out.println("Enter Choice:");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                admin adminObj = new admin("Abhisek");

                adminObj.role();

                int adminChoice;

                do {

                    System.out.println("\n******** Admin Menu ********");
                    System.out.println("1. Add Student");
                    System.out.println("2. View Student");
                    System.out.println("3. Update Student");
                    System.out.println("4. Delete Student");
                    System.out.println("5. Logout");

                    System.out.println("Enter Choice:");
                    adminChoice = sc.nextInt();

                    switch (adminChoice) {

                    case 1:
                        service.addStudent();
                        break;

                    case 2:
                        service.viewStudent();
                        break;

                    case 3:
                        service.updateStudent();
                        break;

                    case 4:
                        service.deleteStudent();
                        break;

                    case 5:
                        System.out.println("Admin Logout");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                } while (adminChoice != 5);

                break;

            case 2:

                NormalUser user = new NormalUser("Student");

                user.role();

                int userChoice;

                do {

                    System.out.println("\n******** User Menu ********");
                    System.out.println("1. View Student");
                    System.out.println("2. Logout");

                    System.out.println("Enter Choice:");
                    userChoice = sc.nextInt();

                    switch (userChoice) {

                    case 1:
                        service.viewStudent();
                        break;

                    case 2:
                        System.out.println("User Logout");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                } while (userChoice != 2);

                break;

            case 3:

                System.out.println("Exiting...");
                break;

            default:

                System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        sc.close();
    }
}