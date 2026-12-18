package problems;

import java.util.Arrays;

class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = 2 * (nums.length);
        int[] newArr = new int[n];

        for (int i = 0;i < n;i++) {
            if (i >= nums.length) {
                newArr[i] = nums[i - nums.length];
            }

            else {
                newArr[i] = nums[i];
            }
        }

        return newArr;
    }
}

public class Concatenation {
    public static void main(String[] args) {
        int[] nums = {1,2,4,7};
        Solution obj = new Solution();
        System.out.println(Arrays.toString(obj.getConcatenation(nums)));
    }
}
