public class Solution2 {
    /**
     * A working solution, improving on solution 1 for LeetCode
     * problem 189, allowing for k to be above nums.length.
     * @param nums input array
     * @param k the number of rotations
     * @return an array rotated k places
     */
    public int[] rotate(int[] nums, int k){
        int[] result = new int[nums.length];

        int originPointer = 0;
        for(int i = k%nums.length; i < nums.length; i++){
            result[i] = nums[originPointer];
            originPointer++;
        }
        for(int i = 0; i < k%nums.length; i++){
            result[i] = nums[originPointer];
            originPointer++;
        }
        return result;
    }
}
