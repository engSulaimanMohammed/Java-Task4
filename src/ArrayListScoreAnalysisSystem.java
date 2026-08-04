import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
public class ArrayListScoreAnalysisSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<>();

        // Add Students scores
        scores.add(85);
        scores.add(70);
        scores.add(95);
        scores.add(90);
        scores.add(60);
        scores.add(65);
        scores.add(80);
        scores.add(75);
        scores.add(88);
        scores.add(56);
        scores.add(52);
        scores.add(98);
        scores.add(82);
        scores.add(40);
        scores.add(60);

        // Display total number of scores
        System.out.println("Total Scores: " + scores.size());

        // Display all scores with indexes
        for (int i = 0; i < scores.size(); i++) {
            System.out.println("Score " + i + ": " + scores.get(i));
        }

        // Calculate Score Statistics
        int TotalScores = 0;
        double Avreage = 0;
        int HighestScore = 0;
        int LowestScore = 0;
        int Passed = 0;
        int Failed = 0;
        int ExcellentGrades = 0;
        int LawGrades = 0;
        String Classification = "";

        for (int i = 0; i < scores.size(); i++) {

            // Calculate Score Statistics
            TotalScores = TotalScores + scores.get(i);
            Avreage = TotalScores / scores.size();

            if (HighestScore < scores.get(i)) {
                HighestScore = scores.get(i);
            } else if (LowestScore > scores.get(i)) {
                LowestScore = scores.get(i);
            }


            // Score Classification
            if (scores.get(i) >= 60) {
                Passed++;
            }
            if (scores.get(i) < 60) {
                Failed++;
            }
            if (scores.get(i) >= 90) {
                ExcellentGrades++;
            }
            if (scores.get(i) < 50) {
                LawGrades++;
            }

        }
        IO.println("\nTotal score :" + TotalScores);
        IO.println("\nAverage score :" + Avreage);
        IO.println("\nHighest score :" + HighestScore);
        IO.println("\nLowest score :" + LowestScore);
        IO.println("\nPassed :" + Passed);
        IO.println("\nFailed :" + Failed);
        IO.println("\nExcellentGrades :" + ExcellentGrades);
        IO.println("\nLawGrades :" + LawGrades);


        // Search for a score
        System.out.print("Enter score: ");
        int searchScore = input.nextInt();

        if (scores.contains(searchScore)) {

            int firstPosition = scores.indexOf(searchScore);
            int occurrences = 0;

            for (int i = 0; i < scores.size(); i++) {
                if (scores.get(i) == searchScore) {
                    occurrences++;
                }
            }

            System.out.println("Score found.");
            System.out.println("First Position: " + firstPosition);
            System.out.println("Occurrences: " + occurrences);

        } else {

            System.out.println("Score not found.");

        }


        // Update Score System
        System.out.print("Enter score index: ");
        int scoreindex = input.nextInt();

        System.out.print("Enter score: ");
        int NewScore = input.nextInt();

        // Replace the old score
        scores.set(scoreindex, NewScore);

        // Display updated scores
        System.out.println("Updated Scores:");

        for (int i = 0; i < scores.size(); i++) {
            System.out.println("Score " + i + ": " + scores.get(i));
        }

        // Remove score by value
        System.out.print("Enter score to remove: ");
        int removeScore = input.nextInt();

        scores.remove(Integer.valueOf(removeScore));

        System.out.println("Scores after removing by value:");
        for (int i = 0; i < scores.size(); i++) {
            System.out.println("Score " + i + ": " + scores.get(i));
        }

        // Remove score by index
        System.out.print("Enter index to remove: ");
        int removeIndex = input.nextInt();

        scores.remove(removeIndex);

        System.out.println("Scores after removing by index:");
        for (int i = 0; i < scores.size(); i++) {
            System.out.println("Score " + i + ": " + scores.get(i));
        }

        // Create a copy of the score list
        ArrayList<Integer> sortedScores = new ArrayList<Integer>(scores);

        // Sort scores from smallest to largest
        Collections.sort(sortedScores);

        // Display ascending scores
        System.out.println("Ascending:");
        System.out.println(sortedScores);

        // Reverse the sorted list
        Collections.reverse(sortedScores);

        // Display descending scores
        System.out.println("Descending:");
        System.out.println(sortedScores);


        // Clear all scores
        scores.clear();

        // Display the empty list
        System.out.println("After Clear:");
        System.out.println(scores);

        // Check if the list is empty
        System.out.println("Is Empty: " + scores.isEmpty());
    }
}