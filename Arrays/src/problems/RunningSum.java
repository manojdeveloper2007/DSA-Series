package problems;

import java.util.Arrays;

public class RunningSum {
    public static int[] runningSum(int[] nums) {
        //prefix sum
        int prevSum = nums[0];
        for(int i = 1;i < nums.length;i++) {
            nums[i] = prevSum + nums[i];
            prevSum = nums[i];
        }

        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        System.out.println(Arrays.toString(runningSum(nums)));
    }
}
