package com.anze.leaning.Array;

/* 请求出一个数组int[]的最大值{4,-1,9,10,23}，并得到对应的下标。 */

public class Array03 {
    public static void main(String[] args) {
        // 定义数据arr，其元素为：4,-1,9,10,23
        int[] arr = {4,-1,9,10,23};
        // 将arr[0]赋值给变量max
            int max = arr[0];
        // 定义index用于接收元素的下标
            int index =0;
        // for循环遍历数据
        for (int i = 1; i < arr.length; i++) {
            // if语句进行判断，若后面的元素比max大，则元素值赋值给max，并使用index记录此元素的下标
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }
        System.out.println(max +" " + index);
    }
}
