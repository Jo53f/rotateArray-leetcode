public class Solution {
    /**
     * A less than ideal solution to LeetCode 189 problem,
     * rotating an array as long as k, the number of rotations,
     * is below nums.length.
     * @param nums the input array
     * @param k the number of rotations
     * @return an array rotated k places
     */
    public int[] rotate(int[] nums, int k){
        int[] result = new int[nums.length];

        int originPointer = 0;
        for(int i = k; i < nums.length; i++){
            result[i] = nums[originPointer];
            originPointer++;
        }
        for(int i = 0; i < k; i++){
            result[i] = nums[originPointer];
            originPointer++;
        }
        return result;
    }
}
