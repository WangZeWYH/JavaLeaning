package com.anze.leaning.Array;

/* 创建一个char类型的26个元素的数组，分别放置'A'-'Z‘。使用for循环访问所有元素并打印出来。提示:char类型数据运算'A'+1->'B' */
public class Array02 {
    public static void main(String[] args) {
        char[] Alphabet = new char[26];
        for (int i = 0; i < Alphabet.length; i++) {
            Alphabet[i] = (char) ('A' + i);
            System.out.print(Alphabet[i] + " ");
        }

    }
}
