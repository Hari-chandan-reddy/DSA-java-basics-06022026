package com.codegnan.dsa06022026.arr;

public class TargetValue {
    public int findIndex(int[] arr, int num) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == num) {
                return i;
            }
        }
    return -1;
    }
}