package number;

public class Nextnumber {
	public static int checksum(int num) {
		int res=0;
		while(num!=0) {
			int rem=num%10;
			res=res+rem;
			num/=10;
		}
		return res;
	}

	public static void main(String[] args) {
		int num=15;
		int next=num+1;
		
		while(checksum(num)*2 != checksum(next)) {
			next++;
		}
		System.out.println(next);

	}

}
