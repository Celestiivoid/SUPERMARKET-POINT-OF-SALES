import java.util.Scanner;
import java.util.ArrayList;
public class POINTOFSALES {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> Product = new ArrayList<>();
    static ArrayList<Double> Price = new ArrayList<>();
    static ArrayList<Integer> Stock = new ArrayList<>();
    static ArrayList<String> cartProduct = new ArrayList<>();
    static ArrayList<Double> cartPricetotal = new ArrayList<>();
    static ArrayList<Integer> cartQuantity = new ArrayList<>();
    static String name = "WORKER";
    static String pass = "WORKER123";
    public static void main(String[] args) {
        while(!LOGIN()) {

        }

        while(true) {
            System.out.println("=====SUPERMARKET-POINT-OF-SALES=====");
            System.out.println("[1] Add product to inventory");
            System.out.println("[2] View Inventory");
            System.out.println("[3] Add to Cart");
            System.out.println("[4] View Cart");
            System.out.println("[5] Remove From Cart");
            System.out.println("[6] Checkout");
            System.out.println("[7] Exit");

            System.out.println("Pick an option: ");
            int option;

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch(NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(option < 1 || option >= 8) {
                System.out.println("Out of range!");
                continue;
            }

            switch(option) {
                case 1 -> ADD();
                case 2 -> VIEWINV();
                case 3 -> ADDCART();
                case 4 -> VIEWCART();
                case 5 -> REMOVECART();
                case 6 -> CHECKOUTCART();
                case 7 -> {
                    while(true) {
                        System.out.println("Do you want to exit? (Yes/No)");
                        String exit = scanner.nextLine();

                        if(exit.equalsIgnoreCase("Yes")) {
                            return;
                        }
                        else if(exit.equalsIgnoreCase("No")) {
                            break;
                        }
                        else {
                            System.out.println("Invalid input!");
                        }
                    }
                }
            }
        }
    }
    static boolean LOGIN() {
        System.out.println("=====SUPERMARKET-POINT-OF-SALES-LOGIN=====");
        System.out.println("USERNAME: ");
        String username = scanner.nextLine();

        if(username.isEmpty()) {
            System.out.println("Username field cannot be empty!");
            return false;
        }

        System.out.println("PASSWORD: ");
        String password = scanner.nextLine();

        if(password.isEmpty()) {
            System.out.println("Password field cannot be empty!");
            return false;
        }

        if(username.equals(name) && password.equals(pass)) {
            System.out.println("Login successful!");
            return true;
        }
        else {
            System.out.println("Invalid credentials!");
            return false;
        }
    }
    static void ADD() {
        while(true) {
            System.out.println("=====ADD-PRODUCT=====");
            System.out.println("Enter product name: ");
            String productName = scanner.nextLine();

            if(productName.isEmpty()) {
                System.out.println("Product field cannot be empty!");
                continue;
            }

            System.out.println("Enter product price: ");
            Double productPrice;

            try {
                productPrice = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(productPrice <= 0.0) {
                System.out.println("Cannot set 0 or negative numbers.");
                continue;
            }

            System.out.println("Enter product stocks: ");
            int productStock;

            try {
                productStock = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(productStock <= 0) {
                System.out.println("Cannot set 0 or negative numbers!");
                continue;
            }

            Product.add(productName);
            Price.add(productPrice);
            Stock.add(productStock);
            System.out.println("=====PRODUCT-RECEIVED=====");
            System.out.println("Product name: " + productName + 
            "\nProduct price per item: " + productPrice +
            "\nProduct allocated stocks: " + productStock +
            "\nPlease check your inventory." +
            "\nSUPERMARKET CORPORATION 2026");
            return;
        }
    }
    static void VIEWINV() {
        System.out.println("=====POS-INVENTORY=====");

        if(Product.isEmpty()) {
            System.out.println("No products inside the inventory.");
            return;
        }
        
        for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
            System.out.println((i + 1) + ".) " + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
        }
    }
    static void ADDCART() {
        while(true) {
            System.out.println("=====ADD-TO-CART=====");

            if(Product.isEmpty()) {
                System.out.println("No available product/s.");
                return;
            }
 
            System.out.println("AVAILABLE PRODUCT:");
            for(int i = 0; i < Product.size() && i < Price.size() && i < Stock.size(); i++) {
                System.out.println((i + 1) + ".) " + Product.get(i) + " | " + Price.get(i) + " | " + Stock.get(i));
            }

            System.out.println("Pick a product to add in your cart: ");
            int addcart;

            try {
                addcart = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(addcart < 1 || addcart > Product.size()) {
                System.out.println("Out of range!");
                continue;
            }


            System.out.println("Amount to buy: ");
            int amount;

            try {
                amount = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(amount <= 0) {
                System.out.println("Cannot set 0 or negative numbers!");
                continue;
            }
            if(Stock.get(addcart - 1) < amount) {
                System.out.println("Insufficient stock");
                continue;
            }

            Stock.set(addcart -1, Stock.get(addcart - 1) - amount);
            cartProduct.add(Product.get(addcart -1));
            cartPricetotal.add(Price.get(addcart -1) * amount);
            cartQuantity.add(amount);
            
            for(int i = 0; i < cartProduct.size() && i < cartQuantity.size() && i < cartPricetotal.size(); i++) {
                System.out.println("Cart received: " + (i + 1) + ".) " + cartProduct.get(i) 
                + " | Qty: " + cartQuantity.get(i) 
                + " | Subtotal: " + cartPricetotal.get(i));
                System.out.println("Please check your cart.");
            }
            return;
        }
    }
    static void VIEWCART() {
        Double total = 0.0;
        System.out.println("=====VIEW-CART=====");

        if(cartProduct.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        for(int i = 0; i < cartProduct.size() && i < cartQuantity.size() && i < cartPricetotal.size(); i++) {
                System.out.println("YOUR CART: ");
                System.out.println((i + 1) + ".) " + cartProduct.get(i) 
                + " | Qty: " + cartQuantity.get(i) 
                + " | Subtotal: " + cartPricetotal.get(i));
                total += cartPricetotal.get(i);
            }
            System.out.println("\nTotal: " + total);
    }
    static void REMOVECART() {
        while(true) {
            System.out.println("=====REMOVE-ITEM=====");

            if(cartProduct.isEmpty()) {
                System.out.println("Your cart is empty!");
                return;
            }

            for(int i = 0; i < cartProduct.size() && i < cartQuantity.size() && i < cartPricetotal.size(); i++) {
                System.out.println("YOUR CART: ");
                System.out.println((i + 1) + ".) " + cartProduct.get(i) 
                + " | Qty: " + cartQuantity.get(i) 
                + " | Subtotal: " + cartPricetotal.get(i));
            }

            System.out.println("Pick an item to remove: ");
            int remove;

            try {
                remove = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(remove < 1 || remove > cartProduct.size()) {
                System.out.println("Out of range!");
                continue;
            }

            System.out.println("Amount to remove: ");
            int amount;

            try {
                amount = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(amount <= 0) {
                System.out.println("Cannot set 0 or negative numbers.");
                continue;
            }

            else if (amount > cartQuantity.get(remove - 1)) {
                System.out.println("Cannot remove more than you own.");
                return;
            }

                Stock.set(remove - 1, Stock.get(remove - 1) + amount);
                cartQuantity.set(remove - 1, cartQuantity.get(remove - 1) - amount);
                cartPricetotal.set(remove - 1, cartPricetotal.get(remove - 1) - Price.get(remove - 1) * amount );

            if(cartQuantity.get(remove - 1) == 0) {
                cartProduct.remove(remove - 1);
                cartQuantity.remove(remove - 1);
                cartPricetotal.remove(remove - 1);
            }

                System.out.println("Successfully removed!");
                return;
        }
    }
    static void CHECKOUTCART() {
        Double total = 0.0;
        Double pay = 0.0;
        Double paytotal = 0.0;
        Double change = 0.0;

        System.out.println("=====CHECKOUT-PRODUCTS=====");
            System.out.println("Your cart: ");
            if(cartProduct.isEmpty()) {
                System.out.println("Your cart is empty!");
                return;
            }

        for(int i = 0; i < cartProduct.size() && i < cartQuantity.size() && i < cartPricetotal.size(); i++) {
                System.out.println("CHECKOUT: ");
                System.out.println((i + 1) + ".) " + "Product name: " + cartProduct.get(i) +
                " Quantity: " + cartQuantity.get(i) +
                " Subtotal: " + cartPricetotal.get(i));
                total += cartPricetotal.get(i);
                System.out.println("Grand total: " + total);
            }
        while(true) {
            System.out.println("Amount to pay: ");

            try {
                pay = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Numbers only!");
                continue;
            }

            if(pay <= 0) {
                System.out.println("Cannot set 0 or negative numbers.");
                continue;
            }
            if(pay < total) {
                System.out.println("Insufficient cash!");
                continue;
            }

            change = pay -= total;
            paytotal += pay += total;
            for(int j = 0; j < cartProduct.size() && j < cartQuantity.size() && j < cartPricetotal.size(); j++) {
                System.out.println("=====RECEIPT=====");
                System.out.println((j + 1) + (".) ") +cartProduct.get(j) +
                 " | " + cartQuantity.get(j) 
                + "x = " + cartPricetotal.get(j));
            }

            cartProduct.clear();
            cartQuantity.clear();
            cartPricetotal.clear();
            System.out.println("TOTAL: " + total);
            System.out.println("CASH: " + paytotal);
            System.out.println("CHANGE: " + change);

            System.out.println("\nThank you! come again!");
            System.out.println("SUPERMARKET CORPORATION 2026");
            return;
        }
    }
}