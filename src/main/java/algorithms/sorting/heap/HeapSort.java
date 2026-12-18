package algorithms.sorting.heap;

/**
 *
 */
public class HeapSort {

    // Main function to sort an array using heap sort
    public void sort(int[] array) {
        int n = array.length;

        // Build the max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }

        // Extract elements one by one from the heap
        for (int i = n - 1; i > 0; i--) {
            // Swap the root (largest element) with the last element
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;

            // Heapify the reduced heap
            heapify(array, i, 0);
        }
    }

    // Function to maintain the heap property
    private void heapify(int[] array, int heapSize, int rootIndex) {
        int largest = rootIndex; // Initialize largest as root
        int leftChild = 2 * rootIndex + 1; // Left child
        int rightChild = 2 * rootIndex + 2; // Right child

        // Check if the left child is larger than the root
        if (leftChild < heapSize && array[leftChild] > array[largest]) {
            largest = leftChild;
        }

        // Check if the right child is larger than the largest so far
        if (rightChild < heapSize && array[rightChild] > array[largest]) {
            largest = rightChild;
        }

        // If the largest is not the root
        if (largest != rootIndex) {
            // Swap the root with the largest
            int swap = array[rootIndex];
            array[rootIndex] = array[largest];
            array[largest] = swap;

            // Recursively heapify the affected sub-tree
            heapify(array, heapSize, largest);
        }
    }

    // Main method to test the Heap Sort implementation
    public static void main(String[] args) {
        HeapSort heapSort = new HeapSort();
        int[] array = {12, 11, 13, 5, 6, 7};

        System.out.println("Original array:");
        printArray(array);

        heapSort.sort(array);

        System.out.println("Sorted array:");
        printArray(array);
    }

    // Utility method to print an array
    private static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

