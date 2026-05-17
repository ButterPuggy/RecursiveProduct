import java.util.Scanner;

public class RecursiveProduct {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] nums = new int[5];

        System.out.println("================================");
        System.out.println("     Recursive Product Program");
        System.out.println("================================");

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            nums[i] = input.nextInt();
        }

        int answer = multiply(nums, 0);

        System.out.println("\n================================");
        System.out.println("Product of the 5 numbers: " + answer);
        System.out.println("================================");

        input.close();
    }

    public static int multiply(int[] nums, int index) {

        if (index == nums.length - 1) {
            return nums[index];
        }

        return nums[index] * multiply(nums, index + 1);
    }
}