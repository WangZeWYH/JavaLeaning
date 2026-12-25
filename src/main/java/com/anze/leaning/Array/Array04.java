package com.anze.leaning.Array;

/* 编写代码实现数组拷贝(内容复制)，将int[]arr1={10,20,30};拷贝到arr2数组 */
public class Array04 {
    public static void main(String[] args) {
        int[] arr1 = {10,20,30};
        int[] arr2 = new int[arr1.length];

        for (int i = 0; i < arr1.length; i++) {
            arr2[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
