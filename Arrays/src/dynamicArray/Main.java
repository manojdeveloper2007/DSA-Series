package dynamicArray;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> marks = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
                ArrayList<Integer> nums = new ArrayList<Integer>();
                nums.add(12);
                nums.add(90);
                marks.add(nums);
        }

        System.out.println(marks);
    }
}
