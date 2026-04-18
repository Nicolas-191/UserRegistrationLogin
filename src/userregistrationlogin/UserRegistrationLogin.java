 package userregistrationlogin;

import java.util.Scanner;

public class UserRegistrationLogin { 
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();
        
        
        String userName = "";
        boolean Username = false;
        while (!Username) {
            System.out.println("GoodDay, please enter Your Username :");
            userName = input.nextLine();
            Username = userName.contains("_") && userName.length() <= 5;
            if (Username) {
                System.out.println("Username is correct");
            } else {
                System.out.println("Your Username must contain an _ and be no longer than five characters in length. Try again.");
            }
        }

        String password = "";
        boolean Password = false;
        while (!Password) {
            System.out.print("Please enter Your Password: ");
            password = input.nextLine();

            boolean hasUpper = false, hasDigit = false, hasSpecial = false;
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (Character.isUpperCase(c)) hasUpper = true;
                else if (Character.isDigit(c)) hasDigit = true;
                else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
            }
            Password = (password.length() >= 8) && hasUpper && hasDigit && hasSpecial;

            if (Password) {
                System.out.println("Password captured.");
            } else {
                System.out.println("Password does not meet complexity requirements; please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.");
            }
        }
        
        String cellNumber = "";
        boolean Cell = false;
        while (!Cell) {
            System.out.print("Please type in your cell phone number with +27: ");
            cellNumber = input.nextLine();
            Cell = true; 

            if (cellNumber.length() == 0 || cellNumber.charAt(0) != '+') {
                Cell = false;
            } else {
                for (int i = 1; i < cellNumber.length(); i++) {
                    if (!Character.isDigit(cellNumber.charAt(i))) {
                        Cell = false;
                        break;
                    }
                }
                if (cellNumber.length() < 3 || cellNumber.length() > 14) {
                    Cell = false;
                }
            }

            if (Cell) {
                System.out.println("Your Cell phone number was successfully added.");
            } else {
                System.out.println("Cell phone number incorrectly formatted or does not contain +27.");
            }
        }
        
        System.out.println("All information captured successfully!");
        
    System.out.println("\nRegistration complete. Please log in.\n");
        
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Please enter username to login: ");
            String loginUser = input.nextLine();
            System.out.print("Please enter password to login: ");
            String loginPass = input.nextLine();
            
            if (loginUser.equals(userName) && loginPass.equals(password)) {
                System.out.println("Welcome " + firstName + ", " + lastName + " it is good to see you again.");
                loggedIn = true; // exit loop
            } else {
                System.out.println("Username or password incorrect, please try again.");
            }
        }
        
        input.close();
    }
}