import java.util.ArrayList;
import java.util.Scanner;
public class AdvancedCustomerOrderManagementSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> orderIds = new ArrayList<>();
        ArrayList<String> customerNames = new ArrayList<>();
        ArrayList<String> productNames = new ArrayList<>();
        ArrayList<Integer> quantities = new ArrayList<>();
        ArrayList<Double> prices = new ArrayList<>();
        ArrayList<String> orderStatus = new ArrayList<>();

        orderIds.add(1001);
        customerNames.add("Ali");
        productNames.add("Laptop");
        quantities.add(2);
        prices.add(750.0);
        orderStatus.add("Pending");

        orderIds.add(1002);
        customerNames.add("Ahmed");
        productNames.add("Mouse");
        quantities.add(5);
        prices.add(15.0);
        orderStatus.add("Completed");

        orderIds.add(1003);
        customerNames.add("Sara");
        productNames.add("Keyboard");
        quantities.add(3);
        prices.add(25.0);
        orderStatus.add("Pending");

        orderIds.add(1004);
        customerNames.add("Fatma");
        productNames.add("Monitor");
        quantities.add(1);
        prices.add(180.0);
        orderStatus.add("Shipped");

        orderIds.add(1005);
        customerNames.add("Omar");
        productNames.add("Printer");
        quantities.add(2);
        prices.add(120.0);
        orderStatus.add("Completed");

        orderIds.add(1006);
        customerNames.add("Mona");
        productNames.add("Tablet");
        quantities.add(1);
        prices.add(350.0);
        orderStatus.add("Pending");

        orderIds.add(1007);
        customerNames.add("Khalid");
        productNames.add("Headphones");
        quantities.add(4);
        prices.add(40.0);
        orderStatus.add("Shipped");

        orderIds.add(1008);
        customerNames.add("Nasser");
        productNames.add("Speaker");
        quantities.add(2);
        prices.add(60.0);
        orderStatus.add("Pending");

        orderIds.add(1009);
        customerNames.add("Aisha");
        productNames.add("USB Drive");
        quantities.add(6);
        prices.add(12.0);
        orderStatus.add("Completed");

        orderIds.add(1010);
        customerNames.add("Salim");
        productNames.add("Webcam");
        quantities.add(2);
        prices.add(55.0);
        orderStatus.add("Pending");

        orderIds.add(1011);
        customerNames.add("Huda");
        productNames.add("Smartphone");
        quantities.add(1);
        prices.add(600.0);
        orderStatus.add("Shipped");

        orderIds.add(1012);
        customerNames.add("Yousef");
        productNames.add("Charger");
        quantities.add(3);
        prices.add(20.0);
        orderStatus.add("Completed");

        orderIds.add(1013);
        customerNames.add("Noor");
        productNames.add("Power Bank");
        quantities.add(2);
        prices.add(45.0);
        orderStatus.add("Pending");

        orderIds.add(1014);
        customerNames.add("Amal");
        productNames.add("SSD");
        quantities.add(1);
        prices.add(110.0);
        orderStatus.add("Completed");

        orderIds.add(1015);
        customerNames.add("Hassan");
        productNames.add("Router");
        quantities.add(2);
        prices.add(80.0);
        orderStatus.add("Shipped");

        // Display Order Information
        IO.println("*****   Display all orders with complete details   *****");
        for (int i = 0 ; i < orderIds.size() ; i++) {
            double Total = quantities.get(i) * prices.get(i);
            IO.println("\nOrder Index " + i + ":");
            IO.println("Order ID: " + orderIds.get(i));
            IO.println("Customer: " + customerNames.get(i));
            IO.println("Product: " + productNames.get(i));
            IO.println("Quantity:  " + quantities.get(i));
            IO.println("Price:  " + prices.get(i));
            IO.println("Total: " + Total);
        }


        IO.println("*****   Add New Order   *****");

        IO.println("\nEnter Customer name: ");
        String NewCustomer = input.nextLine();

        IO.println("\nEnter Product name: ");
        String NewProduct = input.nextLine();

        IO.println("\nEnter Quantity: ");
        int NewQuantity = input.nextInt();

        IO.println("\nEnter Price: ");
        double NewPrice = input.nextDouble();

        IO.println("\nEnter Order status: ");
        String OrderStatus  = input.nextLine();

        // Generate new Order ID
        int newOrderId = orderIds.get(orderIds.size() - 1) + 1;

        // Add new order
        orderIds.add(newOrderId);
        customerNames.add(NewCustomer);
        productNames.add(NewProduct);
        quantities.add(NewQuantity);
        prices.add(NewPrice);
        orderStatus.add(OrderStatus);

        // Display result
        System.out.println("\nOrder added successfully!");
        System.out.println("New Order ID: " + newOrderId);
        System.out.println("Updated Order Count: " + orderIds.size());


        // Calculate Order Statistics
        double totalSales = 0;
        double highestOrder = quantities.get(0) * prices.get(0);
        double lowestOrder = quantities.get(0) * prices.get(0);
        for (int i = 0; i < orderIds.size(); i++) {
            double orderValue = quantities.get(i) * prices.get(i);
            totalSales += orderValue;
            if (orderValue > highestOrder) {
                highestOrder = orderValue;
            } if (orderValue < lowestOrder) {
                lowestOrder = orderValue;
            }
        }
        int totalOrders = orderIds.size();
        double averageOrder = totalSales / (double) totalOrders;

        // Display Report
        IO.println("Total Orders: " + totalOrders);
        IO.println("Total Sales: " + totalSales);
        IO.println("Average Order: " + averageOrder);
        IO.println("Highest Order: " + highestOrder);
        IO.println("Lowest Order: " + lowestOrder);


        int pending = 0;
        int completed = 0;
        int cancelled = 0;
        for (int i = 0; i < orderStatus.size(); i++) {
            if (orderStatus.get(i).equalsIgnoreCase("Pending")) {
                pending++;
            }
            else if (orderStatus.get(i).equalsIgnoreCase("Completed")) {
                completed++;
            }
            else if (orderStatus.get(i).equalsIgnoreCase("Cancelled")) {
                cancelled++;
            }
        }

        // Display results
        IO.println("Pending Orders: " + pending);
        IO.println("Completed Orders: " + completed);
        IO.println("Cancelled Orders: " + cancelled);


        IO.println("1. Search by Order ID");
        IO.println("2. Search by Customer Name");
        IO.print("Choose option: ");
        int choice = input.nextInt();
        input.nextLine();

        boolean found = false;
        if (choice == 1) {
            IO.print("Enter Order ID: ");
            int id = input.nextInt();
            for (int i = 0; i < orderIds.size(); i++) {
                if (orderIds.get(i) == id) {
                    IO.println("Order ID: " + orderIds.get(i));
                    IO.println("Customer: " + customerNames.get(i));
                    IO.println("Product: " + productNames.get(i));
                    IO.println("Quantity: " + quantities.get(i));
                    IO.println("Price: " + prices.get(i));
                    IO.println("Total: " + (quantities.get(i) * prices.get(i)));
                    IO.println("Status: " + orderStatus.get(i));

                    found = true;
                    break;
                }
            }
        } else if (choice == 2) {
            IO.print("Enter Customer Name: ");
            String name = input.nextLine();
            for (int i = 0; i < customerNames.size(); i++) {
                if (customerNames.get(i).equalsIgnoreCase(name)) {
                    IO.println("Order ID: " + orderIds.get(i));
                    IO.println("Customer: " + customerNames.get(i));
                    IO.println("Product: " + productNames.get(i));
                    IO.println("Quantity: " + quantities.get(i));
                    IO.println("Price: " + prices.get(i));
                    IO.println("Total: " + (quantities.get(i) * prices.get(i)));
                    IO.println("Status: " + orderStatus.get(i));
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            IO.println("Order not found.");
        }


        IO.print("Enter Order Index: ");
        int index = input.nextInt();
        input.nextLine();
        if (index >= 0 && index < orderIds.size()) {

            IO.print("Enter New Customer Name: ");
            customerNames.set(index, input.nextLine());

            IO.print("Enter New Product Name: ");
            productNames.set(index, input.nextLine());

            IO.print("Enter New Quantity: ");
            quantities.set(index, input.nextInt());

            IO.print("Enter New Price: ");
            prices.set(index, input.nextDouble());
            input.nextLine();

            IO.print("Enter New Status: ");
            orderStatus.set(index, input.nextLine());

            IO.println("\nOrder Updated Successfully!");

            IO.println("Order ID: " + orderIds.get(index));
            IO.println("Customer: " + customerNames.get(index));
            IO.println("Product: " + productNames.get(index));
            IO.println("Quantity: " + quantities.get(index));
            IO.println("Price: " + prices.get(index));
            IO.println("Total: " + (quantities.get(index) * prices.get(index)));
            IO.println("Status: " + orderStatus.get(index));
        } else {
            IO.println("Invalid Order Index.");
        }

        IO.print("Enter Order Index: ");
        int Index = input.nextInt();
        if (Index >= 0 && Index < orderIds.size()) {
            double total = quantities.get(Index) * prices.get(Index);
            double discount = 0;
            if (total >= 5000) {
                discount = total * 0.15;
            } else if (total >= 2000) {
                discount = total * 0.10;
            } else if (total >= 1000) {
                discount = total * 0.05;
            }

            double finalPrice = total - discount;

            IO.println("Original Price: " + total);
            IO.println("Discount Amount: " + discount);
            IO.println("Final Price: " + finalPrice);
        } else {
            IO.println("Invalid Order Index.");
        }


        IO.print("Enter Order Index: ");
        int ind = input.nextInt();
        if (ind >= 0 && ind < orderIds.size()) {
            orderIds.remove(ind);
            customerNames.remove(ind);
            productNames.remove(ind);
            quantities.remove(ind);
            prices.remove(ind);
            orderStatus.remove(ind);

            IO.println("Order removed successfully.\n");

            // Display updated order list
            for (int i = 0; i < orderIds.size(); i++) {
                IO.println("Order Index: " + i);
                IO.println("Order ID: " + orderIds.get(i));
                IO.println("Customer: " + customerNames.get(i));
                IO.println("Product: " + productNames.get(i));
                IO.println("Quantity: " + quantities.get(i));
                IO.println("Price: " + prices.get(i));
                IO.println("Status: " + orderStatus.get(i));
                IO.println();
            }
        } else {
            IO.println("Invalid Order Index.");
        }

        for (int i = 0; i < orderIds.size() - 1; i++) {
            for (int j = 0; j < orderIds.size() - 1 - i; j++) {

                double total1 = quantities.get(j) * prices.get(j);
                double total2 = quantities.get(j + 1) * prices.get(j + 1);

                if (total1 > total2) {
                    int tempId = orderIds.get(j);
                    orderIds.set(j, orderIds.get(j + 1));
                    orderIds.set(j + 1, tempId);

                    String tempCustomer = customerNames.get(j);
                    customerNames.set(j, customerNames.get(j + 1));
                    customerNames.set(j + 1, tempCustomer);

                    String tempProduct = productNames.get(j);
                    productNames.set(j, productNames.get(j + 1));
                    productNames.set(j + 1, tempProduct);

                    int tempQuantity = quantities.get(j);
                    quantities.set(j, quantities.get(j + 1));
                    quantities.set(j + 1, tempQuantity);

                    double tempPrice = prices.get(j);
                    prices.set(j, prices.get(j + 1));
                    prices.set(j + 1, tempPrice);

                    String tempStatus = orderStatus.get(j);
                    orderStatus.set(j, orderStatus.get(j + 1));
                    orderStatus.set(j + 1, tempStatus);
                }
            }
        }

        IO.print("Enter Quantity: ");
        int quantity = input.nextInt();

        IO.print("Enter Price: ");
        double price = input.nextDouble();
        input.nextLine();

        IO.print("Enter Order Status: ");
        String status = input.nextLine();

        // Validation
        if (quantity <= 0) {
            IO.println("Error: Quantity cannot be less than or equal to zero.");
        } else if (price < 0) {
            IO.println("Error: Price cannot be negative.");
        } else if (!(status.equalsIgnoreCase("Pending")
                || status.equalsIgnoreCase("Completed")
                || status.equalsIgnoreCase("Cancelled"))) {
            IO.println("Error: Invalid Order Status.");
        } else {
            IO.println("Valid Input.");
        }
    }
}
