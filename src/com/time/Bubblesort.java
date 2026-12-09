package com.time;

import java.util.Arrays;

public class Bubblesort extends Object {
	public static int[] sort(int []arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		return arr;
	}

	public static void main(String[] args) {
	 int []arr= {90,75,45,30,15,60};
	 int [] res=sort(arr);
	 System.out.println(Arrays.toString(res));

	}

}
