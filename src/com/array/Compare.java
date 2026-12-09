package com.array;

import java.util.Arrays;

public class Compare {
	public static boolean compare(int [] a,int [] b) {
		if(a.length != b.length) {
			return false;
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]!=b[i]) {
				return false;
			}
		}
		return true;
	}
	
	public static boolean compare1(int [] a,int [] b) {
		int count=0;
		if(a.length != b.length) {
			return false;
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]==b[i]) {
				count++;
			}
		}
		if(count==a.length) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		int[]a= {1,3,2,4,5};
		int[]b= {1,2,3,4,5};
		boolean res=compare1(a, b);
		System.out.println(res);
		System.out.println(Arrays.equals(a, b));
	

	}

}
