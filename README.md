# Habibi Deli

Habibi Deli is a Java console application I built for my second Java capstone. It lets customers order sandwiches, drinks, and chips. Customers can build their own sandwich by picking the size, bread, meat, cheese, and toppings, or they can choose a Philly Cheesesteak or a BLT and customize it. They can also add extras and decide if they want their sandwich toasted.

## Features

- Build a sandwich with different breads, meats, cheeses, toppings, sauces, and sides.
- Add an extra portion of meat or cheese.
- Choose a drink size and flavor or pick chips for $2.75 per bag.
- Calculate the order total using the prices of the items in the order.

## How to run

1. Install Java JDK 17 and open IntelliJ IDEA.
2. Clone or download this repository.
3. In IntelliJ, open the `habibi-deli` folder that contains `pom.xml`.
4. Run `Main` from `src/main/java/com/plurasight/Main.java`.
5. Enter `1` to start an order. Try building a sandwich or choosing a drink.

## Code I’m proud of

I’m proud of my `addMeat()` method because I used a `HashMap` to store each meat type and whether it has an extra portion. 
If the customer already picked bacon and wants extra bacon, the method charges only for the extra portion.
If they ask for extra bacon again, the price stays the same.

```java
public void addMeat(Meat meat, Boolean extra) {
    if (this.meat.containsKey(meat) && this.meat.get(meat) == false) {
        if (extra == true) {
            this.meat.put(meat, extra);
            switch (size) {
                case LARGE -> addPrice(1.50);
                case MEDIUM -> addPrice(1.00);
                case SMALL -> addPrice(0.50);
            }
        }
        return;
    } else if (this.meat.containsKey(meat) && this.meat.get(meat) == true) {
        System.out.println("Your sandwich already has an extra portion of this meat. Please choose a different meat.");
        return;
    } else {
        this.meat.put(meat, extra);
        if (extra) {
            switch (this.size) {
                case LARGE -> addPrice(4.50);
                case MEDIUM -> addPrice(3.00);
                case SMALL -> addPrice(1.50);
            }
        } else {
            this.meat.put(meat,extra);
            switch (this.size) {
                case LARGE -> addPrice(3.00);
                case MEDIUM -> addPrice(2.00);
                case SMALL -> addPrice(1.00);
            }
        }
    }
}
```

## How the project changed

This project took a lot of typing and thinking about how to make each method run without crashing. 
One problem I had was that typing a letter in a number menu made the same error repeat.
I fixed it by clearing the invalid input so the customer could try again.
I learned to test what happens when someone enters the wrong choice, too.


## Receipts.

The `Receipt` class writes the items and total to a text file. The filename uses the date and time in the format `yyyyMMdd-HHmmss.txt`. 
The app saves receipts in `src/main/resources/receipts/` when that folder exists.



## Class diagram

[View my original class diagram](docs/Habibi_Deli_Diagram.pdf)
