package com.operators;

public class Ternary {

	public static void main(String[] args) {
//		int a=15;
//		int b=22;
//		int max=(a<b)?a:b;
//		System.out.println(max);
		int a=15;
		int b=12;
		int c=2;
		int min=(a<b)?(a<c)?a:c:(b<c)?b:c;
		System.out.println(min);
		
		int max=((a>b)&&(a>c))?a:((b>a)&&(b>c))?b:c; 
		System.out.println(max);
        
		

	}
  
}

      