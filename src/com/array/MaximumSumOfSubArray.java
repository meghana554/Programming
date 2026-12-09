package com.array;

public class MaximumSumOfSubArray {
	public static int sum(int[]arr) {
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
				int sum=0;
				for(int l=i;l<=j;l++) {
					sum+=arr[l];
				}
				if(sum>max) {
					max=sum;
				}
			}
		}
		return max;
	}

	public static void main(String[] args) {
		int []arr= {4,3,2,9,5};
		int max=sum(arr);
		System.out.println(max);
	

	}

}
