package com.conditional;

public class Ifelse {

	public static void main(String[] args) {
	
		int per=92;
		if(per>=85) {
			System.out.println("dist");
		}
		if(per>=65) {
			System.out.println("first");
			
		}
		if(per>=40) {
			System.out.println("second");
		}
		if(per>=35) {
			System.out.println("just pass");
		}
		else {
			System.out.println("fail");
		}
		 if(per >=85) {
	    	   System.out.println("dist");
	       }
		 else if(per>=65) {
			 System.out.println("first");
		 }
		 else if(per>=40) {
			 System.out.println("second");
		 }
		 else if(per>=35) {
			 System.out.println("just pass");
		 }
		 else {
			 System.out.println("fail");
		 }

	}

}
