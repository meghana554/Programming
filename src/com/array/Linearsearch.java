package com.array;

public class Linearsearch {
	public static int linear(int a [],int key) {
		for(int i=0;i<a.length; i++) {
			if(key==a[i]) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int []a= {11,22,33,44,55,66,77};
		int key=770;
		System.out.println(linear(a, key));
		
//		2nd method
		
		int index=-1;
		for(int i=0; i<a.length; i++) {
			if(a[i]==key) {
				index=i;
				break;
			}
		}
		System.out.println(index);
		
	}

}
