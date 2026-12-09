package com.array;

public class Max {

	public static void main(String[] args) {
		int [] arr= {11,23,15,24,35,35};
//		int max_val=0;
//		int max_val=arr[0];
		int max_val=Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++) {
			int cur_val=arr[i];
			if(cur_val > max_val) {
				 max_val = cur_val;
			}
		}
		System.out.println(max_val);

	}

}

