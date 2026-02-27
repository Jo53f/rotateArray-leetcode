import java.util.Arrays;

public class Solution3 {
    /**
     * In-place solution to LeetCode problem 189, rotating an array.
     * @param nums input array to be rotated
     * @param k number of places to rotate
     */
    public void rotate(int[] nums, int k){
        k %= nums.length;
        reverse(nums, 0, nums.length);
        reverse(nums, 0, k);
        reverse(nums, k, nums.length);

        IO.println(Arrays.toString(nums));
    }

    public void reverse(int[] nums, int left, int right){
        right--;
        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right --;
        }
    }
}
