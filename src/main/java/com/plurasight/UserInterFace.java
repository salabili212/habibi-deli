package com.plurasight;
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
        int userChoice = getUserChoice(maxValidChoice,minValidChoice);
        if (userChoice == 1) orderScreen();
        if (userChoice == 2) System.exit(0);



    }


    public int getUserChoice(int maxValidChoice,int minValidChoice){

    }
}
