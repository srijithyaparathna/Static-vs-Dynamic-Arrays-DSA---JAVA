import java.util.Arrays;

public class Main {

    // Two Sum using Two Pointers (array must be sorted)
    public static int[] twoSum(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;      // Need a bigger sum
            } else {
                right--;     // Need a smaller sum
            }
        }

        return new int[]{-1, -1}; // No solution found
    }

    public static int[] prefixSums(int[] arr) {
        int[] prefix = new int[arr.length + 1];

        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        return prefix;
    }




    // Reverse an array
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    // Sliding Window: Maximum sum of subarray of size k
    public static int maxSumK(int[] arr, int k) {

        int sum = 0;

        // Calculate first window sum
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int max = sum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i - k];
            max = Math.max(max, sum);
        }

        return max;
    }

    // Print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 6, 8, 10};

        System.out.println("Original Array:");
        printArray(arr);

        // Two Sum Example
        int target = 10;
        int[] result = twoSum(arr, target);

        System.out.println("Target: " + target);
        System.out.println("Indices: " + Arrays.toString(result));

        if (result[0] != -1) {
            System.out.println(
                    "Values: " + arr[result[0]] + " + " +
                            arr[result[1]] + " = " + target
            );
        }

        // Reverse Array Example
        reverse(arr);

        System.out.println("\nReversed Array:");
        printArray(arr);

        // Sliding Window Example
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;

        System.out.println("prefix sum");
        System.out.println(Arrays.toString(prefixSums(nums)));

        int maxSum = maxSumK(nums, k);

        System.out.println("\nSliding Window Example:");
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Window Size: " + k);
        System.out.println("Maximum Sum = " + maxSum);
    }
}