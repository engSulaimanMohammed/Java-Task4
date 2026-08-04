import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class ArrayListProductInventoryManagementSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> productNames = new ArrayList<>();
        ArrayList<Integer> productQuantities = new ArrayList<>();
        ArrayList<Double> productPrices = new ArrayList<>();

        // Add at least 10 products
        productNames.add("Laptop");
        productQuantities.add(5);
        productPrices.add(750.50);

        productNames.add("PC");
        productQuantities.add(2);
        productPrices.add(370.5);

        productNames.add("iPhone18");
        productQuantities.add(7);
        productPrices.add(800.70);

        productNames.add("PowerPank");
        productQuantities.add(2);
        productPrices.add(20.5);

        productNames.add("Charger");
        productQuantities.add(4);
        productPrices.add(3.5);

        productNames.add("iPhone17");
        productQuantities.add(2);
        productPrices.add(250.2);

        productNames.add("Adapter");
        productQuantities.add(7);
        productPrices.add(4.70);

        productNames.add("Keyboard");
        productQuantities.add(2);
        productPrices.add(30.6);

        productNames.add("TV");
        productQuantities.add(7);
        productPrices.add(130.5);

        productNames.add("PS5");
        productQuantities.add(2);
        productPrices.add(170.6);

        // Display Inventory
        IO.println("Inventory:");
        for (int i = 0 ; i < productNames.size() ; i++) {
            IO.println("Product: " + i + ":");
            IO.println("Name: " + productNames.get(i));
            IO.println("Quantity: " + productQuantities.get(i));
            IO.println("Price: " + productPrices.get(i));
        }

        // Add New Product
        IO.print("Enter Product Name: ");
        String NewProduct = input.nextLine();

        IO.print("Enter Product Quantity: ");
        int NewrQuantity = input.nextInt();

        IO.print("Enter Product Price: ");
        double NewrPrice = input.nextDouble();


        // Add the product information to the lists
        productNames.add(NewProduct);
        productQuantities.add(NewrQuantity);
        productPrices.add(NewrPrice);

        // Display updated inventory
        IO.println("Product added successfully. ");


        // Update Product Information
        System.out.println("Updated Inventory:");

        for (int i = 0; i < productNames.size(); i++) {

            System.out.println("Product " + i + ":");
            System.out.println("Name: " + productNames.get(i));
            System.out.println("Quantity: " + productQuantities.get(i));
            System.out.println("Price: " + productPrices.get(i));
            System.out.println();
        }

        //  Search Product System
        // Search product
        input.nextLine();

        System.out.print("Enter Product Name: ");
        String searchProduct = input.nextLine();

        if (productNames.contains(searchProduct)) {

            int position = productNames.indexOf(searchProduct);

            System.out.println("Product found.");
            System.out.println("Product Index: " + position);
            System.out.println("Quantity: " + productQuantities.get(position));
            System.out.println("Price: " + productPrices.get(position));

        } else {

            System.out.println("Product not found.");

        }

        // Stock Analysis
        int totalQuantity = 0;
        double totalValue = 0;

        for (int i = 0; i < productNames.size(); i++) {

            totalQuantity += productQuantities.get(i);
            totalValue += productQuantities.get(i) * productPrices.get(i);

        }

        System.out.println("Total Products: " + productNames.size());
        System.out.println("Total Quantity: " + totalQuantity);
        System.out.println("Inventory Value: " + totalValue);

        // Stock status
        System.out.println("Low Stock:");

        for (int i = 0; i < productNames.size(); i++) {

            if (productQuantities.get(i) < 5 && productQuantities.get(i) > 0) {

                System.out.println(productNames.get(i));

            }

        }

        System.out.println("Out Of Stock:");

        for (int i = 0; i < productNames.size(); i++) {

            if (productQuantities.get(i) == 0) {

                System.out.println(productNames.get(i));
            }
        }

        System.out.println("Available Stock:");

        for (int i = 0; i < productNames.size(); i++) {
            if (productQuantities.get(i) > 0) {
                System.out.println(productNames.get(i));
            }
        }

        //  Stock Status Checking
        System.out.println("Low Stock:");
        for (int i = 0; i < productNames.size(); i++) {
            if (productQuantities.get(i) < 5 && productQuantities.get(i) > 0) {
                System.out.println(productNames.get(i));
            }
        }
        System.out.println("Out Of Stock:");
        for (int i = 0; i < productNames.size(); i++) {
            if (productQuantities.get(i) == 0) {
                System.out.println(productNames.get(i));
            }
        }

        System.out.println("Available Stock:");
        for (int i = 0; i < productNames.size(); i++) {
            if (productQuantities.get(i) > 0) {
                System.out.println(productNames.get(i));
            }
        }

        // Remove product
        System.out.print("Remove Product Index: ");
        int removeIndex = input.nextInt();

        productNames.remove(removeIndex);
        productQuantities.remove(removeIndex);
        productPrices.remove(removeIndex);

        System.out.println("Product removed successfully.");

        System.out.println("Updated Inventory:");

        for (int i = 0; i < productNames.size(); i++) {

            System.out.println("Product " + i + ":");
            System.out.println("Name: " + productNames.get(i));
            System.out.println("Quantity: " + productQuantities.get(i));
            System.out.println("Price: " + productPrices.get(i));
            System.out.println();
        }

        // Sort product names
        ArrayList<String> sortedNames = new ArrayList<String>(productNames);
        Collections.sort(sortedNames);
        System.out.println("Products Sorted By Name:");
        for (int i = 0; i < sortedNames.size(); i++) {
            System.out.println(sortedNames.get(i));
        }
    }
}
