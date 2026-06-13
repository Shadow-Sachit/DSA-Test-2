// Q5 - Binary Search
// File: MyBinarySearch.java
// Array = {9, 21, 34, 48, 57, 66, 83}
// Target = 66

public class MyBinarySearch {
    public static void main(String[] args) {

        int[] array = {9, 21, 34, 48, 57, 66, 83};
        int target = 66;
        int left = 0;
        int right = array.length - 1;
        int steps = 0;
        boolean found = false;

        while (left <= right) {
            int mid = (left + right) / 2;
            int value = array[mid];
            steps++;

            System.out.println("Left=" + left + " Right=" + right + " Mid=" + mid + " Value=" + value);

            if (value == target) {
                found = true;
                System.out.println("Found at index " + mid);
                break;
            } else if (value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }

        System.out.println("Total Steps = " + steps);
    }
}
