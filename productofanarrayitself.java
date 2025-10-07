//https://leetcode.com/problems/product-of-array-except-self/


import java.util.*;

public class productofanarrayitself {
    int n;
    int[] nums;

    // Constructor
    public productofanarrayitself(int x) {
        n = x;
        nums = new int[n];
    }

    // Function to read array
    public void readarray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
    }

    // Function to compute product except self
    int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] product = new int[n];

        // Prefix product
        product[0] = 1;
        for (int i = 1; i < n; i++) {
            product[i] = product[i - 1] * nums[i - 1];
        }

        // Suffix product
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            product[i] *= suffix;
            suffix *= nums[i];
        }

        return product;
    }

    // Function to print result
    void printarray() {
        int[] result = productExceptSelf(nums);
        System.out.println("The product of array except self is:");
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
    }

    // Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int x = sc.nextInt();

        productofanarrayitself obj = new productofanarrayitself(x);
        obj.readarray();
        obj.printarray();
    }
}
