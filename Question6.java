// Q6 - Selection Sort
// File: MySelectionSort.java
// Array = {52, 18, 37, 9, 64}

public class MySelectionSort {

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] array = {52, 18, 37, 9, 64};
        int n = array.length;
        int totalSwaps = 0;

        System.out.print("Before Sorting: ");
        printArray(array);

        for (int i = 0; i < n - 1; i++) {
            System.out.println("--- Pass " + (i + 1) + " ---");

            int minIndex = i;
            System.out.println("Assumed minimum: " + array[minIndex] + " at index " + minIndex);

            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                    System.out.println("New minimum found: " + array[minIndex] + " at index " + minIndex);
                }
            }

            if (minIndex != i) {
                // Swap
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
                totalSwaps++;
                System.out.println("Swapped: " + array[i] + " to index " + i);
            }

            System.out.print("Array after Pass " + (i + 1) + ": ");
            printArray(array);
        }

        System.out.println("Total Swaps: " + totalSwaps);
        System.out.print("After Sorting: ");
        printArray(array);
    }
}
