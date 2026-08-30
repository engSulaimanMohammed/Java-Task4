import java.util.ArrayList;
import java.util.Scanner;
public class BankTransactionManagementSystem {
    public static void main(String[] args) {

        // Create ArrayLists to store account information.
        ArrayList<Integer> accountNumbers = new ArrayList<>();
        ArrayList<String> customerNames = new ArrayList<>();
        ArrayList<Double> balances = new ArrayList<>();
        ArrayList<String> accountTypes = new ArrayList<>();
        ArrayList<String> accountStatus = new ArrayList<>();


        // Add information for account 1.
        accountNumbers.add(10001);
        customerNames.add("Ali");
        balances.add(2500.0);
        accountTypes.add("Savings");
        accountStatus.add("Active");


        // Add information for account 2.
        accountNumbers.add(10002);
        customerNames.add("Ahmed");
        balances.add(4200.0);
        accountTypes.add("Current");
        accountStatus.add("Active");


        // Add information for account 3.
        accountNumbers.add(10003);
        customerNames.add("Sara");
        balances.add(1800.0);
        accountTypes.add("Savings");
        accountStatus.add("Suspended");


        // Add information for account 4.
        accountNumbers.add(10004);
        customerNames.add("Mohammed");
        balances.add(6500.0);
        accountTypes.add("Current");
        accountStatus.add("Active");


        // Add information for account 5.
        accountNumbers.add(10005);
        customerNames.add("Fatma");
        balances.add(3200.0);
        accountTypes.add("Savings");
        accountStatus.add("Active");


        // Add information for account 6.
        accountNumbers.add(10006);
        customerNames.add("Said");
        balances.add(900.0);
        accountTypes.add("Current");
        accountStatus.add("Closed");


        // Add information for account 7.
        accountNumbers.add(10007);
        customerNames.add("Khalid");
        balances.add(7100.0);
        accountTypes.add("Savings");
        accountStatus.add("Active");


        // Add information for account 8.
        accountNumbers.add(10008);
        customerNames.add("Aisha");
        balances.add(2800.0);
        accountTypes.add("Current");
        accountStatus.add("Active");


        // Add information for account 9.
        accountNumbers.add(10009);
        customerNames.add("Salim");
        balances.add(5100.0);
        accountTypes.add("Savings");
        accountStatus.add("Suspended");


        // Add information for account 10.
        accountNumbers.add(10010);
        customerNames.add("Maryam");
        balances.add(3900.0);
        accountTypes.add("Current");
        accountStatus.add("Active");



        // Display all customer account information.
        for (int i = 0; i < accountNumbers.size(); i++) {

            IO.println("Account Index: " + i);
            IO.println("Account Number: " + accountNumbers.get(i));
            IO.println("Customer: " + customerNames.get(i));
            IO.println("Type: " + accountTypes.get(i));
            IO.println("Balance: " + balances.get(i));
            IO.println("Status: " + accountStatus.get(i));
            IO.println("----------------------------");
        }


        // Create Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Create a new customer account.
        IO.print("Enter Customer Name: ");
        String newCustomerName = input.nextLine();

        IO.print("Enter Initial Balance: ");
        double initialBalance = input.nextDouble();
        input.nextLine();


        // Validate the initial balance.
        if (initialBalance < 0) {
            IO.println("Initial balance cannot be negative.");
        } else {
            IO.print("Enter Account Type (Savings / Current): ");
            String newAccountType = input.nextLine();


            // Validate the account type.
            if (!newAccountType.equalsIgnoreCase("Savings")
                    && !newAccountType.equalsIgnoreCase("Current")) {
                IO.println("Invalid account type.");
            } else {
                // Generate a unique account number automatically.
                int newAccountNumber = 10001 + accountNumbers.size();

                // Add the new account information to all ArrayLists.
                accountNumbers.add(newAccountNumber);
                customerNames.add(newCustomerName);
                balances.add(initialBalance);
                accountTypes.add(newAccountType);
                accountStatus.add("Active");

                // Display account creation result.
                IO.println("Account created successfully.");
                IO.println("Account Number: " + newAccountNumber);
            }
        }



        // Deposit money into an existing account.
        IO.print("Enter Account Number: ");
        int depositAccountNumber = input.nextInt();
        int depositIndex = -1;


        // Search for the account number.
        for (int i = 0; i < accountNumbers.size(); i++) {
            if (accountNumbers.get(i) == depositAccountNumber) {
                depositIndex = i;
                break;
            }
        }


        // Check if the account exists.
        if (depositIndex == -1) {
            IO.println("Account not found.");
        } else {
            IO.print("Enter Deposit Amount: ");
            double depositAmount = input.nextDouble();


            // Validate deposit amount.
            if (depositAmount <= 0) {
                IO.println("Deposit amount must be greater than zero.");
            } else {

                // Add deposit amount to the current balance.
                double newBalance = balances.get(depositIndex) + depositAmount;
                balances.set(depositIndex, newBalance);
                IO.println("Deposit completed.");
                IO.println("New Balance: " + newBalance);
            }
        }


        // Withdraw money from an existing account.
        IO.print("Enter Account Number: ");
        int withdrawAccountNumber = input.nextInt();
        int withdrawIndex = -1;


        // Search for the account number.
        for (int i = 0; i < accountNumbers.size(); i++) {

            if (accountNumbers.get(i) == withdrawAccountNumber) {
                withdrawIndex = i;
                break;
            }
        }


        // Check if the account exists.
        if (withdrawIndex == -1) {
            IO.println("Account not found.");
        } else {
            IO.print("Enter Withdrawal Amount: ");
            double withdrawalAmount = input.nextDouble();


            // Validate withdrawal amount.
            if (withdrawalAmount <= 0) {
                IO.println("Withdrawal amount must be greater than zero.");
            } else if (withdrawalAmount > balances.get(withdrawIndex)) {
                IO.println("Insufficient balance.");
            } else {

                // Subtract withdrawal amount from the current balance.
                double remainingBalance =
                        balances.get(withdrawIndex) - withdrawalAmount;
                balances.set(withdrawIndex, remainingBalance);

                IO.println("Withdrawal successful.");
                IO.println("Remaining Balance: " + remainingBalance);
            }
        }


        // Transfer money between two accounts.
        IO.print("Enter Sender Account Number: ");
        int senderAccountNumber = input.nextInt();

        IO.print("Enter Receiver Account Number: ");
        int receiverAccountNumber = input.nextInt();
        int senderIndex = -1;
        int receiverIndex = -1;


        // Search for sender and receiver accounts.
        for (int i = 0; i < accountNumbers.size(); i++) {
            if (accountNumbers.get(i) == senderAccountNumber) {
                senderIndex = i;
            }
            if (accountNumbers.get(i) == receiverAccountNumber) {
                receiverIndex = i;
            }
        }


        // Check if both accounts exist.
        if (senderIndex == -1 || receiverIndex == -1) {
            IO.println("Sender or receiver account not found.");
        } else {
            IO.print("Enter Transfer Amount: ");
            double transferAmount = input.nextDouble();


            // Validate transfer amount.
            if (transferAmount <= 0) {
                IO.println("Transfer amount must be greater than zero.");
            } else if (transferAmount > balances.get(senderIndex)) {
                IO.println("Sender does not have enough balance.");
            } else {

                // Subtract money from sender balance.
                double senderNewBalance =
                        balances.get(senderIndex) - transferAmount;

                // Add money to receiver balance.
                double receiverNewBalance =
                        balances.get(receiverIndex) + transferAmount;

                // Update both balances in the ArrayList.
                balances.set(senderIndex, senderNewBalance);
                balances.set(receiverIndex, receiverNewBalance);

                IO.println("Transfer completed successfully.");
                IO.println("Sender New Balance: " + senderNewBalance);
                IO.println("Receiver New Balance: " + receiverNewBalance);
            }
        }



        // Search for an account by account number or customer name.
        IO.println("Search Options:");
        IO.println("1. Search by Account Number");
        IO.println("2. Search by Customer Name");
        IO.print("Enter your choice: ");

        int searchChoice = input.nextInt();
        input.nextLine();


        // Search by account number.
        if (searchChoice == 1) {

            IO.print("Enter Account Number: ");
            int searchAccountNumber = input.nextInt();
            int searchIndex = -1;


            // Search for the account.
            for (int i = 0; i < accountNumbers.size(); i++) {
                if (accountNumbers.get(i) == searchAccountNumber) {
                    searchIndex = i;
                    break;
                }
            }


            // Display account information.
            if (searchIndex == -1) {
                IO.println("Account not found.");
            } else {
                IO.println("Account Number: " + accountNumbers.get(searchIndex));
                IO.println("Customer: " + customerNames.get(searchIndex));
                IO.println("Type: " + accountTypes.get(searchIndex));
                IO.println("Balance: " + balances.get(searchIndex));
                IO.println("Status: " + accountStatus.get(searchIndex));
            }


            // Search by customer name.
            } else if (searchChoice == 2) {

            IO.print("Enter Customer Name: ");
            String searchCustomerName = input.nextLine();

            int searchIndex = -1;


            // Search for the customer name.
            for (int i = 0; i < customerNames.size(); i++) {
                if (customerNames.get(i).equalsIgnoreCase(searchCustomerName)) {
                    searchIndex = i;
                    break;
                }
            }


            // Display account information.
            if (searchIndex == -1) {
                IO.println("Account not found.");
            } else {
                IO.println("Account Number: " + accountNumbers.get(searchIndex));
                IO.println("Customer: " + customerNames.get(searchIndex));
                IO.println("Type: " + accountTypes.get(searchIndex));
                IO.println("Balance: " + balances.get(searchIndex));
                IO.println("Status: " + accountStatus.get(searchIndex));
            }
        } else {
            IO.println("Invalid search option.");
        }



        // Generate banking statistics report.
        int totalAccounts = accountNumbers.size();
        double totalBalance = 0;
        double highestBalance = balances.get(0);
        double lowestBalance = balances.get(0);


        // Calculate total, highest, and lowest balance.
        for (int i = 0; i < balances.size(); i++) {
            totalBalance += balances.get(i);
            if (balances.get(i) > highestBalance) {
                highestBalance = balances.get(i);
            }
            if (balances.get(i) < lowestBalance) {
                lowestBalance = balances.get(i);
            }
        }


        // Calculate average balance using type casting.
        double averageBalance = totalBalance / (double) totalAccounts;


        // Display banking statistics.
        IO.println("Total Accounts: " + totalAccounts);
        IO.println("Total Balance: " + totalBalance);
        IO.println("Average Balance: " + averageBalance);
        IO.println("Highest Balance: " + highestBalance);
        IO.println("Lowest Balance: " + lowestBalance);



        // Analyze account status.
        int activeAccounts = 0;
        int suspendedAccounts = 0;
        int closedAccounts = 0;


        // Count accounts based on their status.
        for (int i = 0; i < accountStatus.size(); i++) {
            if (accountStatus.get(i).equalsIgnoreCase("Active")) {
                activeAccounts++;
            } else if (accountStatus.get(i).equalsIgnoreCase("Suspended")) {
                suspendedAccounts++;
            } else if (accountStatus.get(i).equalsIgnoreCase("Closed")) {
                closedAccounts++;
            }
        }


        // Display account status analysis.
        IO.println("Active Accounts: " + activeAccounts);
        IO.println("Suspended Accounts: " + suspendedAccounts);
        IO.println("Closed Accounts: " + closedAccounts);


        // Update customer account information.
        IO.print("Enter Account Index: ");
        int updateIndex = input.nextInt();
        input.nextLine();


        // Validate the account index.
        if (updateIndex < 0 || updateIndex >= accountNumbers.size()) {
            IO.println("Invalid account index.");
        } else {
            IO.print("Enter New Customer Name: ");
            String updatedCustomerName = input.nextLine();
            IO.print("Enter New Account Type: ");
            String updatedAccountType = input.nextLine();
            IO.print("Enter New Account Status: ");
            String updatedAccountStatus = input.nextLine();


            // Update account information.
            customerNames.set(updateIndex, updatedCustomerName);
            accountTypes.set(updateIndex, updatedAccountType);
            accountStatus.set(updateIndex, updatedAccountStatus);


            // Display updated account information.
            IO.println("Account updated successfully.");
            IO.println("Account Index: " + updateIndex);
            IO.println("Account Number: " + accountNumbers.get(updateIndex));
            IO.println("Customer: " + customerNames.get(updateIndex));
            IO.println("Type: " + accountTypes.get(updateIndex));
            IO.println("Balance: " + balances.get(updateIndex));
            IO.println("Status: " + accountStatus.get(updateIndex));
        }


        // Remove an account by index.
        IO.print("Enter Account Index to Remove: ");
        int removeIndex = input.nextInt();


        // Validate the account index.
        if (removeIndex < 0 || removeIndex >= accountNumbers.size()) {
            IO.println("Invalid account index.");
        } else {

            // Remove related account information from all ArrayLists.
            accountNumbers.remove(removeIndex);
            customerNames.remove(removeIndex);
            balances.remove(removeIndex);
            accountTypes.remove(removeIndex);
            accountStatus.remove(removeIndex);

            IO.println("Account removed successfully.");


            // Display updated account list.
            for (int i = 0; i < accountNumbers.size(); i++) {
                IO.println("Account Index: " + i);
                IO.println("Account Number: " + accountNumbers.get(i));
                IO.println("Customer: " + customerNames.get(i));
                IO.println("Type: " + accountTypes.get(i));
                IO.println("Balance: " + balances.get(i));
                IO.println("Status: " + accountStatus.get(i));
                IO.println("----------------------------");
            }
        }


        // Sort accounts by balance from lowest to highest.
        for (int i = 0; i < balances.size() - 1; i++) {
            for (int j = i + 1; j < balances.size(); j++) {
                if (balances.get(i) > balances.get(j)) {

                    // Swap account numbers.
                    int tempAccountNumber = accountNumbers.get(i);
                    accountNumbers.set(i, accountNumbers.get(j));
                    accountNumbers.set(j, tempAccountNumber);

                    // Swap customer names.
                    String tempCustomerName = customerNames.get(i);
                    customerNames.set(i, customerNames.get(j));
                    customerNames.set(j, tempCustomerName);

                    // Swap balances.
                    double tempBalance = balances.get(i);
                    balances.set(i, balances.get(j));
                    balances.set(j, tempBalance);

                    // Swap account types.
                    String tempAccountType = accountTypes.get(i);
                    accountTypes.set(i, accountTypes.get(j));
                    accountTypes.set(j, tempAccountType);

                    // Swap account status.
                    String tempAccountStatus = accountStatus.get(i);
                    accountStatus.set(i, accountStatus.get(j));
                    accountStatus.set(j, tempAccountStatus);
                }
            }
        }


        // Display accounts sorted from lowest to highest balance.
        for (int i = 0; i < accountNumbers.size(); i++) {

            IO.println("Account Number: " + accountNumbers.get(i));
            IO.println("Customer: " + customerNames.get(i));
            IO.println("Balance: " + balances.get(i));
            IO.println("----------------------------");
        }




        // Sort accounts by balance from highest to lowest.
        for (int i = 0; i < balances.size() - 1; i++) {
            for (int j = i + 1; j < balances.size(); j++) {
                if (balances.get(i) < balances.get(j)) {

                    // Swap account numbers.
                    int tempAccountNumber = accountNumbers.get(i);
                    accountNumbers.set(i, accountNumbers.get(j));
                    accountNumbers.set(j, tempAccountNumber);

                    // Swap customer names.
                    String tempCustomerName = customerNames.get(i);
                    customerNames.set(i, customerNames.get(j));
                    customerNames.set(j, tempCustomerName);

                    // Swap balances.
                    double tempBalance = balances.get(i);
                    balances.set(i, balances.get(j));
                    balances.set(j, tempBalance);

                    // Swap account types.
                    String tempAccountType = accountTypes.get(i);
                    accountTypes.set(i, accountTypes.get(j));
                    accountTypes.set(j, tempAccountType);

                    // Swap account status.
                    String tempAccountStatus = accountStatus.get(i);
                    accountStatus.set(i, accountStatus.get(j));
                    accountStatus.set(j, tempAccountStatus);
                }
            }
        }


        // Display accounts sorted from highest to lowest balance.
        for (int i = 0; i < accountNumbers.size(); i++) {

            IO.println("Account Number: " + accountNumbers.get(i));
            IO.println("Customer: " + customerNames.get(i));
            IO.println("Balance: " + balances.get(i));
            IO.println("----------------------------");
        }


        // Sort accounts by customer name alphabetically.
        for (int i = 0; i < customerNames.size() - 1; i++) {
            for (int j = i + 1; j < customerNames.size(); j++) {
                if (customerNames.get(i).compareToIgnoreCase(customerNames.get(j)) > 0) {

                    // Swap account numbers.
                    int tempAccountNumber = accountNumbers.get(i);
                    accountNumbers.set(i, accountNumbers.get(j));
                    accountNumbers.set(j, tempAccountNumber);

                    // Swap customer names.
                    String tempCustomerName = customerNames.get(i);
                    customerNames.set(i, customerNames.get(j));
                    customerNames.set(j, tempCustomerName);

                    // Swap balances.
                    double tempBalance = balances.get(i);
                    balances.set(i, balances.get(j));
                    balances.set(j, tempBalance);

                    // Swap account types.
                    String tempAccountType = accountTypes.get(i);
                    accountTypes.set(i, accountTypes.get(j));
                    accountTypes.set(j, tempAccountType);

                    // Swap account status.
                    String tempAccountStatus = accountStatus.get(i);
                    accountStatus.set(i, accountStatus.get(j));
                    accountStatus.set(j, tempAccountStatus);
                }
            }
        }


        // Display accounts sorted alphabetically by customer name.
        for (int i = 0; i < accountNumbers.size(); i++) {

            IO.println("Account Number: " + accountNumbers.get(i));
            IO.println("Customer: " + customerNames.get(i));
            IO.println("Type: " + accountTypes.get(i));
            IO.println("Balance: " + balances.get(i));
            IO.println("Status: " + accountStatus.get(i));
            IO.println("----------------------------");
        }













    }
}
