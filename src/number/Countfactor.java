package number;
import java.lang.String;

public class Countfactor extends Object{
	public static int count(int num) {
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		for(int k=1;k<=10000;k++) {
		int num=k;
		int count=count(num);
//		System.out.println(count);
		
		if(count==2) {
//			System.out.println("prime number");
			System.out.println(num);
		}
//		else {
//			System.out.println("!prime number");
//		}

	}
	}

  }

