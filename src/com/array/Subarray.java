package com.array;

public class Subarray {

	public static void main(String[] args) {
		int []arr= {4,3,2,9,5};
		for(int i=0;i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
				for(int l=i;l<=j;l++) {
					System.out.print(arr[l]+"");
				}
				System.out.println();
			}

		}

	}

}
