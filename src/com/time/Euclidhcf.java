package com.time;

public class Euclidhcf {
	public static int hcf(int a,int b) {
		while(a!=b) {
			if(a>b) {
				a=a-b;
			}
			else {
				b=b-a;
			}
		}
		return a;
	}

	public static void main(String[] args) {
		int a=3;
		int b=7;
		System.out.println(hcf(a,b));
		

	}

}
