package problems;

//Given a zero-based permutation nums (0-indexed),
// build an array ans of the same length where ans[i] = nums[nums[i]] for each 0 <= i < nums.length and return it.
//A zero-based permutation nums is an array of distinct integers from 0 to nums.length - 1 (inclusive).


import java.util.Arrays;

public class BuildArray {

    public static int[] permutation(int[] arr) {
        int[] newArr = new int[arr.length];
        for (int i = 0;i < arr.length;i++) {
            newArr[i] = arr[arr[i]];
        }

        return newArr;
    }

    public static void main(String[] args) {
        int[] arr = {0,2,1,5,3,4};
        System.out.println(Arrays.toString(permutation(arr)));
    }
}
