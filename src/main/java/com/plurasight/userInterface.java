package com.plurasight;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class userInterface {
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
        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, homeScreenMenu);
        if (userChoice == 1) orderScreen(scanner);
        if (userChoice == 2) return;



    }


    // Keep the same order while the customer adds items or reviews checkout.
    public void orderScreen(Scanner scanner) {
        Order order = new Order();
        // Lowest and highest choices allowed on this menu.
        int minValidChoice = 1;
        int maxValidChoice = 5;


        while(true) {
            String orderDetails;

            if (order.getItems().isEmpty()) {
                orderDetails = "Your order is empty.\n";
            } else {
                orderDetails = order.buildOrderDetails();
            }
            String orderScreenMenu = "══════════ HABIBI DELI ══════════\n" +
                    "\n" +
                    "Your Order\n" +
                    orderDetails +
                    "\n" +
                    "  1) Add Sandwich\n" +
                    "  2) Add Drink\n" +
                    "  3) Add Chips\n" +
                    "  4) Checkout\n" +
                    "  5) Cancel Order\n" +
                    "\n" +
                    "Your choice (1–5):";
            System.out.println(orderScreenMenu);
            int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, orderScreenMenu);
            switch (userChoice) {
                case 1 -> addSandwich(scanner, order);
                case 2 -> addDrink(scanner, order);
                case 3 -> addChips(scanner, order);
                case 4 -> {
                    if (order.getItems().isEmpty()) {
                        System.out.println("Add an item before checking out.");
                    } else {
                        checkoutOrder(scanner, order);
                        return;
                    }
                }
                case 5 -> {
                    return;
                }


            }
        }
    }

    private void checkoutOrder(Scanner scanner, Order order){
        int minValidChoice = 1;
        int maxValidChoice = 2;
        String checkoutMenu = "══════════ HABIBI DELI ══════════\n" +
                "Review your order\n" +
                order.buildOrderDetails() +
                "Order total      $" + order.orderTotalPrice() + "\n\n1) Confirm order\n" +
                "2) Cancel order\n" +
                "\n" +
                "Enter your choice (1–2):";

        System.out.println(checkoutMenu);
        int userChoice = getUserChoice(scanner,minValidChoice,maxValidChoice,checkoutMenu);
        switch (userChoice){
            case 1 -> {
                Receipt receipt = new Receipt(order);
                receipt.saveReceipt();
            }
            case 2 -> homeScreen();
        }

    }

    private void addChips(Scanner scanner, Order order){
        int minValidChoice = 1;
        int maxValidChoice = 7;

        String chipsMenu = "Choose your chips ($2.75 each)\n" +
                "\n" +
                "1) Original\n" +
                "2) BBQ\n" +
                "3) Sour Cream & Onion\n" +
                "4) Salt & Vinegar\n" +
                "5) Cheddar\n" +
                "6) Spicy\n" +
                "7) Done\n" +
                "\n" +
                "Enter your choice (1–7):";

        System.out.println(chipsMenu);

        while(true){
            int userChoice = getUserChoice(scanner,minValidChoice,maxValidChoice,chipsMenu);
            // Create a new bag for each selection so later choices do not change earlier items.
            Chips chips = new Chips();
            switch (userChoice){
                case 1 -> chips.addChips(ChipFlavor.ORIGINAL);
                case 2 -> chips.addChips(ChipFlavor.BBQ);
                case 3 -> chips.addChips(ChipFlavor.SOUR_CREAM_AND_ONION);
                case 4 -> chips.addChips(ChipFlavor.SALT_AND_VINEGAR);
                case 5 -> chips.addChips(ChipFlavor.CHEDDAR);
                case 6 -> chips.addChips(ChipFlavor.SPICY);
                case 7 -> {
                    return;
                }
            }
            order.addItem(chips);
            System.out.println("Chips added.\n");
            System.out.println(chipsMenu);
        }
    }

    private void addDrink(Scanner scanner, Order order){
        int minValidChoice = 1;
        int maxValidChoice = 4;
        Drink drink = new Drink();
        Size drinkSize = null;
        String drinkSizeMenu = "Choose your drink size\n" +
                "\n" +
                "1) Small    $2.00\n" +
                "2) Medium   $2.50\n" +
                "3) Large    $3.00\n" +
                "4) Cancel drink\n" +
                "\n" +
                "Enter your choice (1–4):";
        System.out.println(drinkSizeMenu);
        int userChoice = getUserChoice(scanner,minValidChoice,maxValidChoice,drinkSizeMenu);
        switch (userChoice){
            case 1 -> drinkSize = Size.SMALL;
            case 2 -> drinkSize = Size.MEDIUM;
            case 3 -> drinkSize = Size.LARGE;
            case 4 -> {
                return;
            }
        }
        minValidChoice = 1;
        maxValidChoice = 10;
        String drinkMenu ="Choose your drink flavor\n" +
                "\n" +
                " 1) Coca-Cola\n" +
                " 2) Pepsi\n" +
                " 3) Sprite\n" +
                " 4) Fanta\n" +
                " 5) Root Beer\n" +
                " 6) Lemonade\n" +
                " 7) Iced Tea\n" +
                " 8) Orange Juice\n" +
                " 9) Water\n" +
                "10) Cancel drink\n" +
                "\n" +
                "Enter your choice (1–10):";
        System.out.println(drinkMenu);
        DrinkFlavor drinkFlavor = null;
        userChoice = getUserChoice(scanner,minValidChoice,maxValidChoice,drinkMenu);
        switch (userChoice){
            case 1 -> drinkFlavor = DrinkFlavor.COCA_COLA;
            case 2 -> drinkFlavor = DrinkFlavor.PEPSI;
            case 3 -> drinkFlavor = DrinkFlavor.SPRITE;
            case 4 -> drinkFlavor = DrinkFlavor.FANTA;
            case 5 -> drinkFlavor = DrinkFlavor.ROOT_BEER;
            case 6 -> drinkFlavor = DrinkFlavor.LEMONADE;
            case 7 -> drinkFlavor = DrinkFlavor.ICED_TEA;
            case 8 -> drinkFlavor = DrinkFlavor.ORANGE_JUICE;
            case 9 -> drinkFlavor = DrinkFlavor.WATER;
            case 10 -> {
                return;
            }
        }

        assert drinkSize != null;

        drink.addDrink(drinkFlavor,drinkSize);
        System.out.println(drink.drinkDetails() + " added.");
        order.addItem(drink);

    }


    private void addSandwich(Scanner scanner, Order order) {
        int minValidChoice = 1;
        int maxValidChoice = 4;
        String sandwichesMenu =
                "══════════ HABIBI DELI ══════════\n" +
                        "Choose your sandwich\n" +
                        "\n" +
                        "1) Build your own\n" +
                        "2) Philly Cheese Steak — $10.50\n" +
                        "3) BLT — $10.50\n" +
                        "4) Cancel sandwich\n" +
                        "\n" +
                        "Enter your choice (1–4):";
        System.out.println(sandwichesMenu);
        int userChoice = getUserChoice(scanner,minValidChoice,maxValidChoice,sandwichesMenu);


        if(userChoice == 1) {
            Sandwich sandwich = new Sandwich();

            String customSandwichMenu = "1) Choose your toppings\n" +
                    "   Meat, Cheese, and Regular Toppings\n" +
                    "\n" +
                    "2) Would you like your sandwich toasted?\n" +
                    "3) Confirm and add sandwich to your order\n" +
                    "4)Cancel this sandwich\n";


            // Choose the size first because selecting bread adds the base price for that size.
            boolean sizeSelected = processedSandwichSize(scanner, sandwich);
            boolean breadSelected = false;
            if (sizeSelected) breadSelected = processAddBread(scanner, sandwich);


            if (sizeSelected && breadSelected) {
                while (true) {
                    System.out.println(customSandwichMenu);
                    userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, customSandwichMenu);
                    switch (userChoice) {
                        case 1 -> {
                            addToppings(scanner, sandwich);
                        }
                        case 2 -> {
                            toastedSandwich(scanner, sandwich);
                        }
                        case 3 -> {
                            System.out.println(sandwich.sandwichDetail());
                            addSandwichToOrder(sandwich, order);
                            return;
                        }
                        case 4 -> {
                            return;
                        }
                    }
                }
            } else {
                return;
            }
        }else if (userChoice == 2){
            // Add a Philly Cheese Steak to the order.
            PhillyCheeseSteak phillyCheeseSteak = new PhillyCheeseSteak();
            String phillyCheeseSteakMenu = "\n" +
                    "1) Add toppings\n" +
                    "2) Change toast choice\n" +
                    "3) Remove a topping\n" +
                    "4) Confirm and add to order\n" +
                    "5) Cancel sandwich";

            while(true) {
                System.out.println("\nPhilly Cheese Steak");
                System.out.println("Medium (8\") • White bread");
                System.out.println("Meat: " + phillyCheeseSteak.getMeat().keySet());
                System.out.println("Cheese: " + phillyCheeseSteak.getCheese().keySet());
                System.out.println("Regular toppings: " + phillyCheeseSteak.getRegularToppings());
                System.out.println("Sauces: " + phillyCheeseSteak.getSauces());
                System.out.println("Toasted: " + (phillyCheeseSteak.isToasted() ? "Yes" : "No"));
                System.out.println("Price: $" + phillyCheeseSteak.getPrice().setScale(2));
                System.out.println(phillyCheeseSteakMenu);
                userChoice = getUserChoice(scanner, 1, 5, phillyCheeseSteakMenu);
                switch (userChoice) {
                    case 1 -> addOtherTopping(scanner, phillyCheeseSteak);
                    case 2 -> {
                        System.out.println("Toast sandwich?\n" +
                                "1) Yes\n" +
                                "2) No\n");
                        userChoice = getUserChoice(scanner, 1, 2, "Toast sandwich?\n" +
                                "1) Yes\n" +
                                "2) No\n");
                        if (userChoice == 1) phillyCheeseSteak.setToasted(true);
                        if (userChoice == 2) phillyCheeseSteak.setToasted(false);
                    }
                    case 3 -> removeRegularTopping(scanner, phillyCheeseSteak);
                    case 4 -> {
                        order.addItem(phillyCheeseSteak);
                        return;
                    }
                    case 5 -> {
                        return;
                    }

                }
            }

        }else if (userChoice == 3) {
            // Add a BLT to the order.
            BLT blt = new BLT();
            String bltMenu = "\n" +
                    "1) Add toppings\n" +
                    "2) Change toast choice\n" +
                    "3) Remove a topping\n" +
                    "4) Confirm and add to order\n" +
                    "5) Cancel sandwich";
            while(true){
                System.out.println("\nBLT");
                System.out.println("Medium (8\") • White bread");
                System.out.println("Meat: " + blt.getMeat().keySet());
                System.out.println("Cheese: " + blt.getCheese().keySet());
                System.out.println("Regular toppings: " + blt.getRegularToppings());
                System.out.println("Sauces: " + blt.getSauces());
                System.out.println("Toasted: " + (blt.isToasted() ? "Yes" : "No"));
                System.out.println("Price: $" + blt.getPrice().setScale(2));
                System.out.println(bltMenu);
                userChoice = getUserChoice(scanner, 1, 5, bltMenu);
                switch (userChoice) {
                    case 1 -> addOtherTopping(scanner, blt);
                    case 2 -> {
                        System.out.println("Toast sandwich?\n" +
                                "1) Yes\n" +
                                "2) No\n");
                        userChoice = getUserChoice(scanner, 1, 2, "Toast sandwich?\n" +
                                "1) Yes\n" +
                                "2) No\n");
                        if (userChoice == 1) blt.setToasted(true);
                        if (userChoice == 2) blt.setToasted(false);
                    }
                    case 3 -> removeRegularTopping(scanner, blt);
                    case 4 -> {
                        order.addItem(blt);
                        return;
                    }
                    case 5 -> {
                        return;
                    }
                }
            }
        }
    }

    private void removeRegularTopping(Scanner scanner, Sandwich sandwich) {
        ArrayList<RegularTopping> regularToppings = sandwich.getRegularToppings();

        if (regularToppings.isEmpty()) {
            System.out.println("There are no regular toppings to remove.");
            return;
        }

        int minValidChoice = 1;
        int maxValidChoice = regularToppings.size() + 1;

        String removeToppingMenu = "Choose a topping to remove:\n";

        for (int i = 0; i < regularToppings.size(); i++) {
            removeToppingMenu += (i + 1) + ") " + regularToppings.get(i) + "\n";
        }

        removeToppingMenu += maxValidChoice + ") Back to sandwich\n";

        System.out.println(removeToppingMenu);
        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, removeToppingMenu);

        if (userChoice == maxValidChoice) {
            return;
        }

        RegularTopping selectedTopping = regularToppings.get(userChoice - 1);
        sandwich.removeRegularTopping(selectedTopping);
    }

    private void addSandwichToOrder(Sandwich sandwich,Order order){
        order.addItem(sandwich);

    }

    private void toastedSandwich(Scanner scanner, Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 2;
        String toastChoiceMenu = "Would you like your sandwich toasted?\n" +
                "\n" +
                "1) Yes, toast it\n" +
                "2) No, leave it untoasted";

        System.out.println(toastChoiceMenu);
        int userChoice = getUserChoice(scanner,minValidChoice,maxValidChoice,toastChoiceMenu);
        switch (userChoice){
            case 1 -> sandwich.setToasted(true);
            case 2 -> sandwich.setToasted(false);
        }
    }

    public void addToppings(Scanner scanner,Sandwich sandwich) {
        int minValidChoice = 1;
        int maxValidChoice = 6;
        String toppingsMenu = "==============================\n" +
                "     SANDWICH Toppings\n" +
                "==============================\n" +
                "\n" +
                "1) Add meat\n" +
                "2) Add cheese\n" +
                "3) Add other toppings\n" +
                "4) Add sauces\n" +
                "5) Add a side\n" +
                "6) Done with toppings\n" +
                "\n" +
                "Choose a topping category or enter 6 to continue:";

        while(true) {
            System.out.println(toppingsMenu);
            int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, toppingsMenu);

            switch (userChoice) {
                case 1 -> addMeat(scanner, sandwich);
                case 2 -> addCheese(scanner, sandwich);
                case 3 -> addOtherTopping(scanner, sandwich);
                case 4 -> addSauce(scanner, sandwich);
                case 5 -> addSide(scanner, sandwich);
                case 6 -> {
                    return;
                }
            }
        }

    }

    private void addSide(Scanner scanner, Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 3;


        String sauceMenu = "==============================\n" +
                "      SANDWICH TOPPINGS\n" +
                "         Choose a Side\n" +
                "==============================\n" +
                "\n" +
                "1) Au jus\n" +
                "2) Sauce on the side\n" +
                "3) Back to toppings\n" +
                "\n" +
                "Enter your choice (1–3):";

        while (true) {
            System.out.println(sauceMenu);
            int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, sauceMenu);

            switch (userChoice) {
                case 1 -> sandwich.addSide(Sides.au_jus);
                case 2 -> sandwich.addSide(Sides.sauce);
                case 3 -> {
                    return;
                }
            }
        }
    }

    private void addSauce(Scanner scanner, Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 7;



        String sauceMenu = "==============================\n" +
                "      SANDWICH TOPPINGS\n" +
                "         Choose a Sauce\n" +
                "==============================\n" +
                "\n" +
                "All sauces are included.\n" +
                "\n" +
                "1) Mayo\n" +
                "2) Mustard\n" +
                "3) Ketchup\n" +
                "4) Italian\n" +
                "5) Thousand Island Dressing\n" +
                "6) Vinaigrette\n" +
                "7) Back to toppings\n" +
                "\n" +
                "Enter your choice (1–7):";

        while (true) {
            System.out.println(sauceMenu);
            int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, sauceMenu);

            switch (userChoice) {
                case 1 -> sandwich.addSauce(Sauce.mayo);
                case 2 -> sandwich.addSauce(Sauce.mustard);
                case 3 -> sandwich.addSauce(Sauce.ketchup);
                case 4 -> sandwich.addSauce(Sauce.italian);
                case 5 -> sandwich.addSauce(Sauce.thousand_island);
                case 6 -> sandwich.addSauce(Sauce.vinaigrette);
                case 7 -> {
                    return;
                }
            }
        }

    }

    private void addOtherTopping(Scanner scanner, Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 10;

        String toppingsMenu = "==============================\n" +
                "      SANDWICH TOPPINGS\n" +
                "        Other Toppings\n" +
                "==============================\n" +
                "\n" +
                "All regular toppings are included.\n" +
                "\n" +
                " 1) Lettuce\n" +
                " 2) Peppers\n" +
                " 3) Onions\n" +
                " 4) Tomatoes\n" +
                " 5) Jalapeños\n" +
                " 6) Cucumbers\n" +
                " 7) Pickles\n" +
                " 8) Guacamole\n" +
                " 9) Mushrooms\n" +
                "10) Back to toppings\n" +
                "\n" +
                "Enter your choice (1–10):";

        while(true) {
            System.out.println(toppingsMenu);
            int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, toppingsMenu);

            switch (userChoice) {
                case 1 -> sandwich.addRegularToppings(RegularTopping.lettuce);
                case 2 -> sandwich.addRegularToppings(RegularTopping.peppers);
                case 3 -> sandwich.addRegularToppings(RegularTopping.onions);
                case 4 -> sandwich.addRegularToppings(RegularTopping.tomatoes);
                case 5 -> sandwich.addRegularToppings(RegularTopping.jalapeños);
                case 6 -> sandwich.addRegularToppings(RegularTopping.cucumbers);
                case 7 -> sandwich.addRegularToppings(RegularTopping.pickles);
                case 8 -> sandwich.addRegularToppings(RegularTopping.guacamole);
                case 9 -> sandwich.addRegularToppings(RegularTopping.mushrooms);
                case 10 -> {
                    return;
                }
            }
        }
    }

    private void addCheese(Scanner scanner,Sandwich sandwich){
        int minValidChoice = 1;
        int maxValidChoice = 5;
        String cheesMenu = "==============================\n" +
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
        System.out.println(cheesMenu);

        int userChoice = getUserChoice(scanner, minValidChoice, maxValidChoice, cheesMenu);
        int extra;
        switch (userChoice) {
            case 1 -> {
                System.out.println("Would you like extra American?\n1)Yes\n2)No");
                extra = getUserChoice(scanner, 1, 2, "Would you like extra American?\n1)Yes\n2)No");
                if (extra == 1) {
                    sandwich.addCheese(Cheese.american,true);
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

        System.out.println(meatMenu);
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
                    sandwich.addMeat(Meat.chicken, true);
                } else {
                    sandwich.addMeat(Meat.chicken, false);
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
                sandwich.chooseBread(Bread.white);
            }
            case 2 -> {
                sandwich.chooseBread(Bread.wheat);
            }
            case 3 -> {
                sandwich.chooseBread(Bread.rye);
            }
            case 4 -> {
                sandwich.chooseBread(Bread.wrap);
            }
            case 5 -> {
                return false;
            }
        }
        return true;


    }

    public boolean processedSandwichSize(Scanner scanner, Sandwich sandwich){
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


        boolean setSizeResult = false;
        switch (userChoice) {
            case 1 -> {
                sandwich.setSize(Size.SMALL);
                setSizeResult = true;
            }
            case 2 -> {
                sandwich.setSize(Size.MEDIUM);
                setSizeResult = true;
            }
            case 3 -> {
                sandwich.setSize(Size.LARGE);
                setSizeResult = true;
            }
            case 4 -> {
                return setSizeResult;
            }

        }
        return setSizeResult;
    }

    public int getUserChoice (Scanner scanner,int minValidChoice, int maxValidChoice, String menu){

        while (true) {
            try {
                int userChoice = scanner.nextInt();
                if (userChoice >= minValidChoice && userChoice <= maxValidChoice) {
                    return userChoice;
                }else{

                    System.out.println("Invalid input please Try again:).\n");
                }
            } catch (InputMismatchException missMatch) {

                System.out.println("Invalid input please Try again:).\n" + menu);
                // Clear the invalid input so the next attempt can read a new choice.
                scanner.nextLine();
            }
        }
    }


}

