package problems;

import java.util.Arrays;

public class CurrentNumber {
    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int count;
        int[] newArr = new int[nums.length];
        for (int i = 0;i < nums.length;i++) {
            count = 0;
            for(int j = 0;j < nums.length;j++) {
                if (i == j) {
                    continue;
                }

                if (nums[i] > nums[j]) {
                    count++;
                }
            }
            newArr[i] = count;
        }

        return newArr;
    }

    public static void main(String[] args) {
        int[] nums = {8,2,1,3,2};
        System.out.println(Arrays.toString(smallerNumbersThanCurrent(nums)));
    }
}
