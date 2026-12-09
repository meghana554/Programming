package number;

public class AveragePrime {
	public static int count(int num) {
		int count =0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		double sum=0;
		int c=0;
		for(int k=1; ;k++) {
			int num=k;
			int count=count(num); 
			if(count==2) {
				sum+=num;
				c++;
				System.out.println(num);
				if(c==50) {
					System.out.println(sum/50);
					System.out.println(c);
					break;
				}
			}
		}

	}

}
