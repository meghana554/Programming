package number;

public class Printpalindrome {
	public static int reverse(int num) {
		int rev=0;
		while(num!=0) {
			int rem=num%10;
			rev=(rev*10)+rem;
			num/=10;
		}
		return rev;
	}

	public static void main(String[] args) {
		
		for(int k=1;k<=10000;k++) {
			int num=k;
			int rev=reverse(num);
			if(num==rev) {
			
				System.out.println(num);
				
			}
		}
	

	}

}
