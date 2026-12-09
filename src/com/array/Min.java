package com.array;

public class Min {

	public static void main(String[] args) {
		int arr[]= {12,23,34,12,11,4};
		int min_val=arr[0];
		for(int i=0; i<arr.length; i++) {
			int cur_val=arr[i];
			if(cur_val<min_val) {
				min_val=cur_val;
			}
		}
		System.out.println(min_val); 
		
		

	}

}
