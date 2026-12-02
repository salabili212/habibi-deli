package com.plurasight;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterFace {
    public void homeScreen(){
        Scanner scanner = new Scanner(System.in);

        // Lowest and highest choices allowed on this menu.
        int minValidChoice = 1;
        int maxValidChoice = 2;

        String homeScreenMenu = "══════════ HABIBI DELI ══════════\n" +
                "\n" +
                "Welcome! Ready to place an order?\n" +
                "\n" +
                "  1) Start a new order\n" +
                "  2) Exit\n" +
                "\n" +
                "Your choice (1 or 2):";
        System.out.println(homeScreenMenu);
        int userChoice = getUserChoice(scanner , maxValidChoice, minValidChoice, homeScreenMenu);
        if (userChoice == 1) orderScreen();
        if (userChoice == 2) System.exit(0);

    }


    public int getUserChoice(Scanner scanner,int maxValidChoice,int minValidChoice, String menu){

        while(true){
            try {
                int userChoice = scanner.nextInt();
                if(userChoice >= minValidChoice && userChoice <= maxValidChoice){
                    return userChoice;
                }
            }catch (InputMismatchException missMatch){
                System.out.println("Invalid input please Try :).\n" + menu);
            }
        }
    }

    public void orderScreen(){
        // Lowest and highest choices allowed on this menu.
        int minValidChoice = 1;
        int maxValidChoice = 5;
        String orderScreenMenu = "══════════ HABIBI DELI ══════════\n" +
                "\n" +
                "Your Order\n" +
                "Your order is empty.\n" +
                "\n" +
                "  1) Add Sandwich\n" +
                "  2) Add Drink\n" +
                "  3) Add Chips\n" +
                "  4) Checkout\n" +
                "  5) Cancel Order\n" +
                "\n" +
                "Your choice (1–5):";

        int userChoice = getUserChoice()
    }

}
