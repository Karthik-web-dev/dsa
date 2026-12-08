package tuf.step_2.sorting;

import java.io.*;
import java.util.*;

public class QuickSort {
  static final boolean LOCAL = true;

  public int[] quickSort(int[] arr) {
    int n = arr.length;
    solve(arr, 0, n - 1);
    return arr;
  }

  // Sorts the current index range recursively.
  private void solve(int[] arr, int low, int high) {
    // Empty and single-value ranges are already sorted.
    if (low >= high) {
      return;
    }

    // Split the range into smaller and greater sides using the pivot.
    int pivotIndex = partitionArray(arr, low, high);

    // Values before the pivot are sorted independently.
    solve(arr, low, pivotIndex - 1);

    // Values after the pivot are sorted independently.
    solve(arr, pivotIndex + 1, high);
  }

  // Places the pivot in the final sorted position.
  private int partitionArray(int[] arr, int low, int high) {
    int pivot = arr[high];
    int smallerIndex = low - 1;

    // Every scanned value is compared with the pivot once.
    for (int current = low; current < high; current++) {
      // Values no greater than the pivot belong in the left region.
      if (arr[current] <= pivot) {
        smallerIndex++;
        int temp = arr[smallerIndex];
        arr[smallerIndex] = arr[current];
        arr[current] = temp;
      }
    }

    // The pivot is placed directly after the left region.
    int temp = arr[smallerIndex + 1];
    arr[smallerIndex + 1] = arr[high];
    arr[high] = temp;

    return smallerIndex + 1;
  }

  public static void main(String[] args) throws Exception {
    if (LOCAL) {
      // Redirect input and output when running locally
      System.setIn(new FileInputStream("input.txt"));
      System.setOut(new PrintStream("output.txt"));
    }
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    ArrayList<Integer> input = new ArrayList<>();
    for (int y = 0; y < n; y++) {
      int number = sc.nextInt();
      input.add(number);
    }

    // function

    for (int z = 0; z < n; z++) {
      System.out.println(input.get(z));
    }
  }
}
