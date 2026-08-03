import java.util.Arrays;
import java.util.Scanner;
public class ArrayDataAnalyzerSystem {
    public static void main(String[] args) {  //
        Scanner input = new Scanner(System.in);

        // Create and initialize array
        int[] numbers = {45, 12, -5, 90, 33, 12, 0, 67, -20, 88, 45, 100, 7, -3, 55};

        // Display array information
        System.out.println("Total Number of Elements: " + numbers.length);
        System.out.println("First Element: " + numbers[0]);
        System.out.println("Last Element: " + numbers[numbers.length - 1]);

        System.out.println("\nAll Elements:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " = " + numbers[i]);
        }

        // Variables
        int sum = 0;
        int largest = numbers[0];
        int smallest = numbers[0];
        double average;

        int positive = 0;
        int negative = 0;
        int zero = 0;
        int even = 0;
        int odd = 0;

        // Array statistics and classification
        for (int i = 0; i < numbers.length; i++) {

            sum = sum + numbers[i];

            if (numbers[i] > largest) {
                largest = numbers[i];
            }

            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }

            if (numbers[i] > 0) {
                positive++;
            } else if (numbers[i] < 0) {
                negative++;
            } else {
                zero++;
            }

            if (numbers[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        average = (double) sum / numbers.length;

        // Display statistics
        System.out.println("\nArray Statistics");
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Maximum = " + largest);
        System.out.println("Minimum = " + smallest);

        // Number classification
        System.out.println("\nNumber Classification");
        System.out.println("Positive Numbers: " + positive);
        System.out.println("Negative Numbers: " + negative);
        System.out.println("Zeros: " + zero);
        System.out.println("Even Numbers: " + even);
        System.out.println("Odd Numbers: " + odd);

        // Search system
        System.out.print("\nEnter Number: ");
        int searchNumber = input.nextInt();

        boolean found = false;
        int firstIndex = -1;
        int occurrences = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == searchNumber) {

                if (!found) {
                    firstIndex = i;
                }

                found = true;
                occurrences++;
            }
        }

        if (found) {
            System.out.println("Number Found.");
            System.out.println("First Index: " + firstIndex);
            System.out.println("Occurrences: " + occurrences);
        } else {
            System.out.println("Number Not Found.");
        }

        // Update array values
        System.out.print("\nEnter Index: ");
        int index = input.nextInt();

        System.out.print("Enter New Value: ");
        int newValue = input.nextInt();

        numbers[index] = newValue;

        System.out.println("\nUpdated Array:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        // Reverse array
        System.out.println("\nReverse Array:");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        // Sorting and comparison
        int[] sortedNumbers = Arrays.copyOf(numbers, numbers.length);

        Arrays.sort(sortedNumbers);

        System.out.println("\nSorted Array:");

        for (int i = 0; i < sortedNumbers.length; i++) {
            System.out.print(sortedNumbers[i] + " ");
        }

        System.out.println();

        System.out.println("Smallest Value: " + sortedNumbers[0]);
        System.out.println("Largest Value: " + sortedNumbers[sortedNumbers.length - 1]);

    }
}





