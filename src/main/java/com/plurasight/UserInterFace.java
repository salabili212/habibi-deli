package com.plurasight;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterFace {
    public void homeScreen() {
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
        int userChoice = getUserChoice(scanner, maxValidChoice, minValidChoice, homeScreenMenu);
        if (userChoice == 1) orderScreen(scanner);
        if (userChoice == 2) System.exit(0);

    }


    public void orderScreen(Scanner scanner) {
        Order order = new Order();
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

        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, orderScreenMenu);
        switch (userChoice) {
            case 1 -> addSandwich(scanner, order);
            case 2 -> addDrink(scanner);
            case 3 -> addChips(scanner);
            case 1 -> checkoutOrder(scanner);
            default -> {
                return;
            }

        }


    }


    public void addSandwich(Scanner scanner, Order order) {
        Sandwich sandwich = new Sandwich();
        int minValidChoice = 1;
        int maxValidChoice = 3;
        String sandwichMenu = "1) Choose your toppings\n" +
                "   Meat, Cheese, and Regular Toppings\n" +
                "\n" +
                "2) Would you like your sandwich toasted?\n" +
                "3)Cancel this sandwich\n";

        //todo:chech the variable names if they are good
        boolean hasSize = proccessAddSize(scanner, sandwich);
        boolean hasBread = processAddBread(scanner, sandwich);


        if (hasSize && hasBread) {
            System.out.println(sandwichMenu);
            int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, sandwichMenu);
            switch (userChoice) {
                case 1 -> {
                    chooseToping(scanner, sandwich)
                };
                case 2 -> {
                    toasteSandwich(scanner, sandwich, order)
                };
                default -> {
                    return;
                }
            }
        } else {
            return;
        }


    }

    public void addToppings(Scanner scanner,Sandwich sandwich) {
        int minValidChoice = 1;
        int maxValidChoice = 5;
        String toppingsMenu = "==============================\n" +
                "     SANDWICH Toppings\n" +
                "==============================\n" +
                "\n" +
                "1) Add meat\n" +
                "2) Add cheese\n" +
                "3) Add other toppings\n" +
                "4) Add sauces\n" +
                "5) Done with toppings\n" +
                "\n" +
                "Choose a topping category or enter 5 to continue:";
        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, toppingsMenu);

        switch (userChoice) {
            case 1 -> addMeat(scanner,sandwich);
            case 2 -> addCheese(scanner,sandwich);
            case 3 -> addOtherTopping(scanner,sandwich);
            case 4 -> addSauce(scanner,sandwich);
            default -> {
                return;
            }
        }

    }

    private void addCheese(Scanner scanner,Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 7;
        String meatMenu = "==============================\n" +
                "      SANDWICH TOPPINGS\n" +
                "        Choose Cheese\n" +
                "==============================\n" +
                "\n" +
                "1) American\n" +
                "2) Provolone\n" +
                "3) Cheddar\n" +
                "4) Swiss\n" +
                "5) Back to toppings\n" +
                "\n" +
                "Enter your choice (1–5):";

        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, meatMenu);
        int extra;
        switch (userChoice) {
            case 1 -> {
                System.out.println("Would you like extra American?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra American?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addCheese(Cheese.american,true)
                } else {
                    sandwich.addCheese(Cheese.american, false);
                }
            }
            case 2 -> {
                System.out.println("Would you like extra Provolone?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra Provolone?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addCheese(Cheese.provolone, true);
                } else {
                    sandwich.addCheese(Cheese.provolone, false);
                }
            }
            case 3 -> {
                System.out.println("Would you like extra Cheddar?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra Cheddar?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addCheese(Cheese.cheddar, true);
                } else {
                    sandwich.addCheese(Cheese.cheddar, false);
                }
            }
            case 4 -> {
                System.out.println("Would you like extra Roast Swiss?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra Roast Swiss?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addCheese(Cheese.swiss, true);
                } else {
                    sandwich.addCheese(Cheese.swiss, false);
                }
            }
            case 5 -> {
                return;
            }

        }
    }


    public void addMeat(Scanner scanner, Sandwich sandwich) {
        int minValidChoice = 1;
        int maxValidChoice = 7;
        String meatMenu = "==============================\n" +
                "      SANDWICH TOPPINGS\n" +
                "         Choose Meat\n" +
                "==============================\n" +
                "\n" +
                "1) Steak\n" +
                "2) Ham\n" +
                "3) Salami\n" +
                "4) Roast Beef\n" +
                "5) Chicken\n" +
                "6) Bacon\n" +
                "7) Back to toppings\n" +
                "\n" +
                "Enter your choice (1–7):";

        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, meatMenu);
        int extra;
        switch (userChoice) {
            case 1 -> {
                System.out.println("Would you like extra steak?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra steak?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addMeat(Meat.steak, true);
                } else {
                    sandwich.addMeat(Meat.steak, false);
                }
            }
            case 2 -> {
                System.out.println("Would you like extra ham?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra ham?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addMeat(Meat.ham, true);
                } else {
                    sandwich.addMeat(Meat.ham, false);
                }
            }
            case 3 -> {
                System.out.println("Would you like extra salami?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra salami?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addMeat(Meat.salami, true);
                } else {
                    sandwich.addMeat(Meat.salami, false);
                }
            }
            case 4 -> {
                System.out.println("Would you like extra Roast Beef?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra Roast Beef?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addMeat(Meat.roast_beef, true);
                } else {
                    sandwich.addMeat(Meat.roast_beef, false);
                }
            }
            case 5 -> {
                System.out.println("Would you like extra chicken?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra chicken?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addMeat(Meat.roast_beef, true);
                } else {
                    sandwich.addMeat(Meat.roast_beef, false);
                }
            }
            case 6 -> {
                System.out.println("Would you like extra Bacon?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra Bacon?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addMeat(Meat.bacon, true);
                } else {
                    sandwich.addMeat(Meat.bacon, false);
                }
            }
            case 7 -> {
                return;
            }

        }
    }

    public boolean processAddBread (Scanner scanner, Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 5;
        String breadMenu = "==============================\n" +
                "     BUILD YOUR SANDWICH\n" +
                "         Choose Bread\n" +
                "==============================\n" +
                "\n" +
                "1) White\n" +
                "2) Wheat\n" +
                "3) Rye\n" +
                "4) Wrap\n" +
                "5)Cancel\n" +
                "Choose your bread (1–5):";

        System.out.println(breadMenu);
        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, breadMenu);


        switch (userChoice) {
            case 1 -> {
                sandwich.choosBread(Bread.white);
                return true;
            }
            case 2 -> {
                sandwich.choosBread(Bread.wheat);
                return true;
            }
            case 3 -> {
                sandwich.choosBread(Bread.rye);
                return true;
            }
            case 4 -> {
                sandwich.choosBread(Bread.wrap);
                return true;
            }
            case 5 -> {
                return false;
            }
        }


    }
    public boolean proccessAddSize (Scanner scanner, Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 4;
        String breadMenu = "==============================\n" +
                "    Choose Your Sandwich Size\n" +
                "==============================\n" +
                "\n" +
                "1) Small  (4)   $5.50\n" +
                "2) Medium (8)   $7.00\n" +
                "3) Large  (12)  $8.50\n" +
                "4)cancel\n" +
                "Enter your choice (1–4):";

        System.out.println(breadMenu);
        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, breadMenu);


        switch (userChoice) {
            case 1 -> {
                sandwich.setSize(Size.LARGE);
                return true;
            }
            case 2 -> {
                sandwich.setSize(Size.MEDIUM);
                return true;
            }
            case 3 -> {
                sandwich.setSize(Size.SMALL);
                return true;
            }
            case 4 -> {
                return false;
            }

        }
    }

    public int getUserChoice (Scanner scanner,int minValidChoice, int maxValidChoice, String menu){

        while (true) {
            try {
                int userChoice = scanner.nextInt();
                if (userChoice >= minValidChoice && userChoice <= maxValidChoice) {
                    return userChoice;
                }
            } catch (InputMismatchException missMatch) {
                System.out.println("Invalid input please Try again:).\n" + menu);
            }
        }
    }


}

