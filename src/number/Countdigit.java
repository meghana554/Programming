package number;

public class Countdigit {
	public static int count(int num) {
		int count=0;
		while(num!=0) {
			num/=10;
			count++;	
		}
		return count;
	}

	public static void main(String[] args) {
		int num=1234;
		int digit=count(num);
		System.out.println(digit);

	}

}
