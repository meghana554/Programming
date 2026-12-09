package number;

public class Krishnamurthy {
	public static int check_krish(int num) {
		int res=0;
		while(num!=0) {
			int rem=num%10;
			res=res+Factorial.fact(rem);
			num/=10;	
		}
		return res;
	}

	public static void main(String[] args) {
		int  num=145;
		int res=check_krish(num);
		if(num==res) {
			System.out.println("it is krishnamurthy number");
		}
		else {
			System.out.println("not");
		}

	}

}
