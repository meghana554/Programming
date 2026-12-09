package com.array;
import java.util.Arrays;

public class Clockwise {
		public static int[] rotate(int []arr){
			int temp=arr[arr.length-1];
			for(int i=arr.length-2;i>=0;i--) {
				arr[i+1]=arr[i];
			}
			arr[0]=temp;
			return arr;
			
		}

	public static void main(String[] args) {
		int []arr= {1,2,3,4,5,6,7,8};
//		System.out.println(Arrays.toString(rotate(arr)));
		
		for(int i=0;i<=4202%arr.length;i++) {
			rotate(arr);
			
		}
		System.out.println(Arrays.toString(arr));
		

	}

}
