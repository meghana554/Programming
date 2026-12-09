package com.time;

public class Lame {
	public static int hcf(int a,int b) {
	while(a!=0 && b!=0) {
		if(a>b) {
			a=a%b;
		}
		else {
			b=b%a;
		}
	}
	if(a!=0) {
		return a;
	}
	return b;
	
}

	public static void main(String[] args) {
		int a=3;
		int b=7;
		System.out.println(hcf(a, b));
		

	}

}
