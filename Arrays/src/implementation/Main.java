package implementation;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        declare array   --> compile time
        int[] arr1;

//        initialization   --> runtime ,actually creates object in heap
        arr1 = new int[5];

        Scanner sc = new Scanner(System.in);

//        take input
        for (int i = 0;i < arr1.length;i++) {
            System.out.print("Enter Nunber "+(i+1) + " : ");
            arr1[i] = sc.nextInt();
        }

//        display using loops
//        for (int i = 0;i < arr1.length;i++) {
//            System.out.print(arr1[i] + " ");
//        }

//        display using enhance loop
//        for (int i : arr1) {
//            System.out.print(i + " ");
//        }

//        using toString()
        System.out.println(Arrays.toString(arr1));
    }
}
