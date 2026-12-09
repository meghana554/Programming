package number;

public class Palindrome {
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
		int num=12321;
		int rev=reverse(num);
		if(num==rev) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}

	}

}
