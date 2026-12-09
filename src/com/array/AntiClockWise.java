package com.array;

import java.util.Arrays;

public class AntiClockWise {
	public static int[] rotate(int []arr){
		int temp=arr[0];
		for(int i=1;i<arr.length;i++) {
			arr[i-1]=arr[i];
		}
		arr[arr.length-1]=temp;
		return arr;
		
	}

	public static void main(String[] args) {
		int []arr= {10,20,30,40,50,60,70};
//		int []rot=rotate(arr);
//		System.out.println(Arrays.toString(rot));
		for(int i=1;i<=4203%arr.length;i++) {
			rotate(arr);
		}
		System.out.println(Arrays.toString(arr));
		

	}

}
