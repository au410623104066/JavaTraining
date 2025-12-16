public class RotateArrayRight {
    public static void rotateRight(int[] nums, int k) {
        int n = nums.length;
        k = k % n; 
        reverse(nums, 2, n - 1);
        reverse(nums, 3, k - 1);
        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {10,20,30,70,50,60,70};
        int k = 3;
        rotateRight(nums, k);
        System.out.println(java.util.Arrays.toString(nums)); 
    }
    
}