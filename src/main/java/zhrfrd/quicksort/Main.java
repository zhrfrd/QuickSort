package zhrfrd.quicksort;

public class Main {
    public static void main(String[] args) {
        int[] array = {4, 1, 6, 2, 8, 9, 4, 4, 6, 1, 2, 1, 0, 3};

        quickSort(array, 0, array.length - 1);

        for (int num : array) {
            System.out.print(num);
        }
    }

    private static void quickSort(int[] array, int start, int end) {
        // Base case
        if (end <= start) {
            return;
        }

        // Pivot is the point from where we want to separate the smallest numbers from the bigger ones.
        int pivot = updatePivot(array, start, end);
        quickSort(array, start, pivot - 1);
        quickSort(array, pivot + 1, end);
    }

    private static int updatePivot(int[] array, int start, int end) {
        int i = start - 1;

        // This pointer will increment every time there is a number smaller than the
        // current pivot (which is always at the extreme right of the current array).
        // When 'j' reaches the end - 1 'i' will be in the new pivot position
        for (int j = start; j < end; j ++) {
            // Make sure to move all the numbers smaller than pivot to the left of the array
            if (array[j] <= array[end]) {
                i ++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // The array now will have the smaller numbers on the left side and the bigger numbers on the right side.
        // This variable swap will move the last number of the array (which is the original pivot)
        // to after the smallest numbers.
        i ++;
        int temp = array[i];
        array[i] = array[end];
        array[end] = temp;

        // Return the new pivot position
        return i;
    }
}