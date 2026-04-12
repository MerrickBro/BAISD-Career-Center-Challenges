import java.util.Scanner;

@SuppressWarnings("ConvertToTryWithResources")

public class Application {
    // -== Methods ==-
    public static void reorderCart(Item[] mC, Item[] tC, int cC, int tCC) { // mC = Main Cart --- tC = Temp Cart --- cC = Cart Count --- tCC = Temp Cart Count
        initializeArray(tC);
        tCC = 0;
        for (int i = 0; i < 25; i++) {
            if (mC[i] != null) {
                tCC++;
                tC[tCC - 1] = mC[i];
            }
        }
        initializeArray(mC);
        for (int i = 0; i < 25; i++) {
            if (i >= cC) {
                mC[i] = null;
            } else {
                mC[i] = tC[i];
            }
        }
    }

    public static void initializeArray(Item[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = null;
        }
    }

    public static void main(String[] args) {
        // -== Variables ==-
        Scanner input = new Scanner(System.in);
        Item[] items = new Item[7];

        int choice;
        int itemChoice;

        Item[] cart = new Item[25]; // Max of 20 items in the cart
        initializeArray(cart);
        int cartCount = 0;
        Item[] tempCartStorage = new Item[25]; // Used for resorting cart items
        initializeArray(tempCartStorage);
        int tempCartCount = 0;

        double subtotal;
        final double taxRate = 0.06;
        double total;

        // -== Program ==-
        // Create store items
        items[0] = new Item("Milk", 1.25);
        items[1] = new Item("Cheese", 1.50);
        items[2] = new Item("Apple", 1.00);
        items[3] = new Item("Donuts (dozen)", 4.50);
        items[4] = new Item("Strawberries", 2.00);
        items[5] = new Item("Bread", 2.00);
        items[6] = new Item("Pineapple", 1.50);

        do {
            System.out.println("\nMenu:");
            System.out.println("1.) View Items");
            System.out.println("2.) Add Item");
            System.out.println("3.) Remove Item");
            System.out.println("4.) View cart");
            System.out.println("5.) Checkout");
            System.out.println("6.) Exit Program");
            System.out.print("Enter your choice (1-6): ");
            choice = input.nextInt();
            input.nextLine();

            // Switch statement with the choice as a selector
            switch (choice) {
                // Get the choice
                case 1 -> {
                    System.out.println("\nWelcome to the shop!\n");
                    for (int i = 0; i < 7; i++) {
                        System.out.println((i + 1) + ".\t$" + items[i].getPrice() + "\t" + items[i].getName());
                    }
                }
                case 2 -> {
                    System.out.println("\nType the numbers of the items you want, type 0 to exit.\n");
                    reorderCart(cart, tempCartStorage, cartCount, tempCartCount);
                    itemChoice = 99;
                    while (itemChoice != 0) {
                        itemChoice = input.nextInt();
                        input.nextLine();
                        if (itemChoice > 0 && itemChoice <= 7 ) {
                            cart[cartCount] = items[itemChoice - 1];
                            System.out.println(items[itemChoice - 1].getName() + " Added!");
                            cartCount++;
                        } else if (itemChoice != 0) {
                            System.err.println("Incorrect input, must be a correct number from the shop's list");
                        }
                    }
                }
                case 3 -> {
                    System.out.println("\nType the numbers of the items you don't want, type 0 to exit.\n");
                    reorderCart(cart, tempCartStorage, cartCount, tempCartCount);
                    
                    for (int i = 0; i < 25; i++) {
                        if (cart[i] != null) {
                            System.out.println((i + 1) + ".\t$" + cart[i].getPrice() + "\t" + cart[i].getName());
                        }
                    }
                    
                    itemChoice = 99;
                    while (itemChoice != 0) {
                        itemChoice = input.nextInt();
                        input.nextLine();
                        if (itemChoice > 0 && itemChoice <= 25 && cart[itemChoice - 1] != null) {
                            System.out.println(cart[itemChoice - 1].getName() + " Removed.");
                            cart[itemChoice - 1] = null;
                            cartCount--;
                        } else if (itemChoice != 0 && cart[itemChoice - 1] == null) {
                            System.err.println("Incorrect input, must be a correct number from the shop's list");
                        }
                    }
                }
                case 4 -> {
                    reorderCart(cart, tempCartStorage, cartCount, tempCartCount);
                    System.out.println("\nWelcome to your cart!\n");
                    subtotal = 0;
                    for (int i = 0; i < 25; i++) {
                        if (cart[i] != null) {
                            System.out.println((i + 1) + ".\t$" + cart[i].getPrice() + "\t" + cart[i].getName());
                            subtotal += cart[i].getPrice();
                        }
                    }
                    System.out.println("Current subtotal: $" + subtotal);
                }
                case 5 -> {
                    System.out.println("\nWelcome to the checkout!\n");
                    reorderCart(cart, tempCartStorage, cartCount, tempCartCount);
                    subtotal = 0;
                    for (int i = 0; i < 25; i++) {
                        if (cart[i] != null) {
                            System.out.println((i + 1) + ".\t$" + cart[i].getPrice() + "\t" + cart[i].getName());
                            subtotal += cart[i].getPrice();
                        }
                    }
                    System.out.println("Subtotal: $" + subtotal);
                    System.out.println("Tax: $" + String.format("%.2f", (subtotal * taxRate)));
                    total = (subtotal + (subtotal * taxRate));
                    System.out.println("Total: $" + String.format("%.2f", total));
                }
                case 6 -> {
                    System.out.println("\n------------\n  Goodbye!  \n------------\n");
                }

                default ->
                    System.err.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        } while (choice != 6);

        input.close();
        System.exit(0);
    }
}