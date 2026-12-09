package com.array;

public class Averageeven {
	public static double sum(int []arr) {
		int count=0;
		double sum=0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]%2==0) {
				count++;
				sum+=arr[i];
				
			}
		}
		return sum/count;
		
	}

	public static void main(String[] args) {
		int []arr= {12,13,24,25,46,78,22};
		double res=sum(arr);
		System.out.println(res);
		


	}

}
