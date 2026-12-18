package problems;

import java.util.Arrays;

public class Shuffle {
    public static int[] shuffle(int[] nums, int n) {
        int[] newArr = new int[nums.length];

        int k = 0;
        int j = n;
        for (int i = 0;i < nums.length;i++) {
            if (i % 2 == 0) {
                newArr[i] = nums[k];
                k++;
            }
            else{
                newArr[i] = nums[j];
                j++;
            }
        }

        return newArr;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        System.out.println(Arrays.toString(shuffle(arr,4)));
    }
}
