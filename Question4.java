// Q4 - Linear Search
// File: MyLinearSearch.java
// Array = {33, 8, 71, 19, 56, 44, 27}
// Target = 56

public class MyLinearSearch {
    public static void main(String[] args) {

        int[] array = {33, 8, 71, 19, 56, 44, 27};
        int target = 56;
        int steps = 0;
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            steps++;
            System.out.println("Checking index " + i + " value " + array[i]);

            if (array[i] == target) {
                found = true;
                System.out.println("Found at index " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }

        System.out.println("Total Steps = " + steps);
    }
}
