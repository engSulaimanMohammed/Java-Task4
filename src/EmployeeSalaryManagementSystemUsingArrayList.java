import java.util.ArrayList;
import java.util.Scanner;
public class EmployeeSalaryManagementSystemUsingArrayList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> employeeNames = new ArrayList<>();
        ArrayList<Integer> employeeIds = new ArrayList<>();
        ArrayList<Double> employeeSalaries = new ArrayList<>();

        // Add at least 10 employees.
        employeeIds.add(1000);
        employeeNames.add("Eng.Sulaiman");
        employeeSalaries.add(5000.9);

        employeeIds.add(1001);
        employeeNames.add("Eng.Mohammed");
        employeeSalaries.add(3200.990);

        employeeIds.add(1002);
        employeeNames.add("Eng.Aziz");
        employeeSalaries.add(501.0);

        employeeIds.add(1003);
        employeeNames.add("Said");
        employeeSalaries.add(700.2);

        employeeIds.add(1004);
        employeeNames.add("Ali");
        employeeSalaries.add(400.5);

        employeeIds.add(1005);
        employeeNames.add("Hamid");
        employeeSalaries.add(700.5);

        employeeIds.add(1006);
        employeeNames.add("Salah");
        employeeSalaries.add(400.9);

        employeeIds.add(1007);
        employeeNames.add("Sara");
        employeeSalaries.add(1500.6);

        employeeIds.add(1008);
        employeeNames.add("Maryam");
        employeeSalaries.add(2900.4);

        employeeIds.add(1009);
        employeeNames.add("Noor");
        employeeSalaries.add(3000.6);

        // Display all employees with their details.
        IO.println("\n***** employees with their details *****");
        for (int i = 0 ; i < employeeNames.size() ; i++) {
            IO.println("\nEmployee" + i + ":");
            IO.println("ID :" + employeeIds.get(i));
            IO.println("Name :" + employeeNames.get(i));
            IO.println("Salary :" + employeeSalaries.get(i));
        }

            // Calculate Salary Statistics.
            double TotalSalaryPaid = 0;
            double HighestSalary = employeeSalaries.get(0);
            double LowestSalary = employeeSalaries.get(0);
            for (int i = 0 ; i < employeeNames.size() ; i++) {

                TotalSalaryPaid += employeeSalaries.get(i);
                if (employeeSalaries.get(i) > HighestSalary) {
                    HighestSalary = employeeSalaries.get(i);
                } else if (employeeSalaries.get(i) < LowestSalary) {
                    LowestSalary = employeeSalaries.get(i);
                }
            }

            double AverageSalary = TotalSalaryPaid / employeeNames.size();
            IO.println("\n***** Calculate Salary Statistics *****");
            IO.println("\nTotal Employees: " + employeeNames.size());
            IO.println("Total Salary: " + TotalSalaryPaid);
            IO.println("AverageSalary: " + AverageSalary);
            IO.println("HighestSalary: " + HighestSalary);
            IO.println("LowestSalary: " + LowestSalary);



            // Salary Category Analysis
            int HighSalary = 0;
            int MediumSalary = 0;
            int LowSalary = 0;

            for (int i = 0 ; i < employeeSalaries.size() ; i++) {
                if (employeeSalaries.get(i) > 1000) {
                    HighSalary++;
                } else if (employeeSalaries.get(i) > 500 && employeeSalaries.get(i) < 1000 ) {
                    MediumSalary++;
                } else {
                    LowSalary++;
                }
            }
            IO.println("\n***** Salary Category Analysis  *****");
            IO.println("\nHigh Salary Employees: " + HighSalary);
            IO.println("Medium Salary Employees: " + MediumSalary);
            IO.println("Low Salary Employees: " + LowSalary);


            //  Search Employee System
             IO.println("\n*****  Search Employee System   *****");
            IO.print("\nEnter employee ID: ");
            int SearchID = input.nextInt();
            if (employeeIds.contains(SearchID)) {
                int position = employeeIds.indexOf(SearchID);

            System.out.println("Employee found.");
            System.out.println("Employee Name: " + employeeNames.get(position));
            System.out.println("Employee Salary: " + employeeSalaries.get(position));
            System.out.println("Employee Position: " + position);

            } else {
                System.out.println("Employee not found.");
            }


            // Update Employee Salary
            IO.println("\n*****   Update Employee Salary   *****");
            IO.print("\nEnter Employee Index: ");
            int EmployeeIndex = input.nextInt();

            IO.print("Enter New Salary: ");
            double  NewSalary = input.nextDouble();

            // Update Salary
            employeeSalaries.set(EmployeeIndex,NewSalary);
            IO.println("\nSalary updated successfully.");


            // Remove Employee
            IO.println("\n*****   Remove Employee   *****");
            IO.print("\nEnter Employee Index To Remove: ");
            int RemovedIndex = input.nextInt();
            employeeIds.remove(RemovedIndex);
            employeeNames.remove(RemovedIndex);
            employeeSalaries.remove(RemovedIndex);
            IO.println("Employee removed successfully.");

            for (int i = 0 ; i < employeeNames.size() ; i++) {
                IO.println("\nEmployee" + i + ":");
                IO.println("ID :" + employeeIds.get(i));
                IO.println("Name :" + employeeNames.get(i));
                IO.println("Salary :" + employeeSalaries.get(i));
            }


        // Sort employees by salary (Lowest to Highest)
        for (int i = 0; i < employeeSalaries.size() - 1; i++) {

            for (int j = i + 1; j < employeeSalaries.size(); j++) {

                if (employeeSalaries.get(i) > employeeSalaries.get(j)) {

                    // Swap salaries
                    double tempSalary = employeeSalaries.get(i);
                    employeeSalaries.set(i, employeeSalaries.get(j));
                    employeeSalaries.set(j, tempSalary);

                    // Swap names
                    String tempName = employeeNames.get(i);
                    employeeNames.set(i, employeeNames.get(j));
                    employeeNames.set(j, tempName);

                    // Swap IDs
                    int tempId = employeeIds.get(i);
                    employeeIds.set(i, employeeIds.get(j));
                    employeeIds.set(j, tempId);

                }

            }

        }

        System.out.println("\nSalary Ranking (Lowest to Highest):");

        for (int i = 0; i < employeeNames.size(); i++) {

            System.out.println((i + 1) + ". " + employeeNames.get(i)
                    + " - " + employeeSalaries.get(i));

        }


        // Sort employees by salary (Highest to Lowest)
        for (int i = 0; i < employeeSalaries.size() - 1; i++) {

            for (int j = i + 1; j < employeeSalaries.size(); j++) {

                if (employeeSalaries.get(i) < employeeSalaries.get(j)) {

                    // Swap salaries
                    double tempSalary = employeeSalaries.get(i);
                    employeeSalaries.set(i, employeeSalaries.get(j));
                    employeeSalaries.set(j, tempSalary);

                    // Swap names
                    String tempName = employeeNames.get(i);
                    employeeNames.set(i, employeeNames.get(j));
                    employeeNames.set(j, tempName);

                    // Swap IDs
                    int tempId = employeeIds.get(i);
                    employeeIds.set(i, employeeIds.get(j));
                    employeeIds.set(j, tempId);

                }

            }

        }

        System.out.println("\nSalary Ranking (Highest to Lowest):");

        for (int i = 0; i < employeeNames.size(); i++) {

            System.out.println((i + 1) + ". " + employeeNames.get(i)
                    + " - " + employeeSalaries.get(i));

        }

        // Employee salary bonus calculation
        double bonus;
        double finalSalary;

        System.out.println("\nEmployee Salary Bonus:");

        for (int i = 0; i < employeeNames.size(); i++) {

            if (employeeSalaries.get(i) >= 1000) {
                bonus = employeeSalaries.get(i) * 0.10;
            } else if (employeeSalaries.get(i) >= 500) {
                bonus = employeeSalaries.get(i) * 0.05;
            } else {
                bonus = employeeSalaries.get(i) * 0.02;
            }

            finalSalary = employeeSalaries.get(i) + bonus;

            System.out.println("Employee Name: " + employeeNames.get(i));
            System.out.println("Current Salary: " + employeeSalaries.get(i));
            System.out.println("Bonus Amount: " + bonus);
            System.out.println("Final Salary: " + finalSalary);
            System.out.println();

        }


























    }
}
