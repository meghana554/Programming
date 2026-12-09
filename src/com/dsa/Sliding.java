package com.dsa;

import com.array.Max;

public class Sliding {
	
	public static int max(int [] arr,int k) {
		int maxCount=0;
		
		for(int i=0;i<arr.length-k;i++) {
			int count=0;
			for(int j=i;j<i+k;j++) {
				if(arr[j]==1) {
					count++;
				}
			}
			if(count>maxCount) {
				maxCount=count;
			}
		}
		return maxCount;
		
	}
	
	public static int maxSlid(int [] arr,int k) {
		int count=0;
		
		for(int i=0;i<k;i++) {
			if(arr[i]==1) {
				count++;
			}
		}
		int max=count;
		for(int i=k;i<arr.length;i++) {
			if(arr[i]==1) {
				count++;
			}
			if(arr[i-k]==1) {
				count--;
			}
			if(count>max) {
				max=count;
			}
		}
		return max;
	}
	public static void main(String[] args) {
		int [] arr= {1,1,0,1,0,1,1,0,0};
		System.out.println(max(arr, 2));
		System.out.println(maxSlid(arr, 2));
		String s="";
		for(int i=0;i<=s.length()-k)
		
	}

}
