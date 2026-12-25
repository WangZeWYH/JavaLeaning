package com.anze.leaning.Array;

/* 要求:把数组的元素内容反转。ArrayReverse.javaarr {11,22,33,44,55,66} > {66, 55,44,33,22,11} */
public class Array05 {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44,55,66};
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
