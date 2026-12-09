package number;

public class Armstrong {
	public static int check_arm(int num) {
		int digit=Countdigit.count(num);
		int res=0;
		while(num!=0) {
			int rem=num%10;
			res=res+(int)(Math.pow(rem, digit));
			num/=10;
		}
		return res;
	}

	public static void main(String[] args) {
		int num=1634;
		int res=check_arm(num);
		if(num==res) {
			System.out.println("armstrong");
		}
		else {
			System.out.println("not armstrong");
		}

	}

}
