package com.practice;

public class Test {
	public static int first(int[]arr) {
		int k=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=1;j<arr.length;j++) {
				if(arr[k]==arr[j]) {
					return arr[k];
				}
			}
			k++;
		}
		return 0;
	}
	
	public static int subarray(int []arr) {
		int max_length=0;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
				int sum=0;
				int length=0;
				for(int l=0;l<j;l++) {
					sum+=arr[l];
					length++;
				}
				if(length>max_length && sum==0) {
					max_length=length;
				}	
			}	
		}
		return max_length;
	}
	
	public static int automorphic(int num) {
		int count=0;
		int res=num*num;
		int auto=0;
		int reverse_auto=0;
		while(num!=0) {
			num/=10;
			count++;
		}
		while(count!=0) {
			int rem=res%10;
			auto=(auto*10)+rem;
			res/=10;
			count--;
		}
		while(auto!=0) {
			int rem=auto%10;
			reverse_auto=(reverse_auto*10)+rem;
			auto/=10;
			
			
		}
		return reverse_auto;
	}
	
	public static int sum(int  num) {
		int res=0;
		while(num!=0) {
			int rem=num%10;
			res+=rem;
			num/=10;
		}
		
		return res;
	}
		
	public static int reverse(int i) {
//		20 → reverse = 2 → |20 - 2| = 18 → divisible by 6 ✅
		int res=0;
		while(i!=0) {
			int rem=i%10;
			res=(res*10)+rem;
			i/=10;	
		}
		return res;
		
	}
	
	public static int days(int i,int j,int k) {
		int days=0;
		for(int n=i;n<=j;n++) {
			int diff=n-reverse(n);
//			System.out.println(diff);
			if(diff % k == 0) {
				days++;
				
			}
		}
		return days;
	}
	
	
	public static int divide(int num) {
		int count=0;
		int c=0;
		while(num!=0) {
			num/=10;
			c++;
		}
//		int rem=0;
		int temp=num;
		while(num!=0) {
			int rem=num%10;
			if(temp%rem!=0) {
				count++;
			}
			
		}
		return c-count;
	}
		
	  public static void main(String[] args) {
//		Given an array, find the first element that repeats  
//		(not the most frequent — the one whose first occurrence comes earliest). 
//		�
//		� Example: 
//		[5, 3, 4, 3, 5, 6] → Output: 5 
		
		int[] arr= {5,3,4,3,6};
		System.out.println(first(arr));
		
//		Find the longest subarray with sum = 0. 
//				�
//				� Example: [1, -1, 3, 2, -2, -3, 3] 
//				�
//				� Output: length = 6 
		int []brr= {1,-1,3,2,-2,-3,3};
		System.out.println(subarray(brr));
		
//		3. 
//		Automorphic Number 
//		Check if a number’s square ends with the same number. 
//		�
//		� Example: 25 → 625 → YES 
		
		
		int num=25;
		int auto=automorphic(num);
		if(num==auto) {
			System.out.println("automorphic");
		}
		else {
			System.out.println("not automorphic");
		}
		
//		.Sum of Digits Until Single Digit 
//		Keep summing digits until one digit remains. 
//		�
//		� Example: 9875 → 9+8+7+5=29 → 2+9=11 → 1+1=2 
//		return 2 
		
		int n=9875;
		int res=(sum(n));
		while(res>9) {
			res=sum(res);
			
		}
		System.out.println(res);
		
//		Example : Input:                      
//			i = 20, j = 23, k = 6 
//			Explanation 
//			 Output: 2 
//			20 → reverse = 2 → |20 - 2| = 18 → divisible by 6 ✅ 
//			21 → reverse = 12 → |21 - 12| = 9 → not divisible ❌ 
//			22 → reverse = 22 → |22 - 22| = 0 → divisible ✅ 
//			23 → reverse = 32 → |23 - 32| = 9 → not divisible ❌
		
		int i=20;
		int j=23;
		int k=6;
		System.out.println(days(i, j, k));
		
		
//		Input:                       
//			n = 124 
//			Explanation 
//			Output: 3 
//			Digit 1 → 124 % 1 = 0 ✅ 
//			Digit 2 → 124 % 2 = 0 ✅ 
//			Digit 4 → 124 % 4 = 0 ✅ 
		
		
		int number=124;
		System.out.println(divide(number));
		
		
		
		
		
		
	}

}
