package com.array;

import java.util.Arrays;

public class reverseArray {
	public static int[] reverse(int arr[]) {
		int i=0;
		int j=arr.length-1;
		while(i<=j) {
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			i++;
			j--;
		}
	return arr;
	}

	public static void main(String[] args) {
		int []arr= {10,20,30,40,50,60,70};
//		int i=0;
//		int j=arr.length-1;
//		while(i<=j) {
//			int temp=arr[i];
//			arr[i]=arr[j];
//			arr[j]=temp;
//			i++;
//			j--;
//		}
		
	 int[]rev=reverse(arr);
	 System.out.println(Arrays.toString(rev));
		
	}

}
