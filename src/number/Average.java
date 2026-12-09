package number;

public class Average {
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
//		int count=0;
//		int x=50;
//		float sum=0;
//		for(int k=1; ; k++) {
//			int num=k;
//			int rev=reverse(num);
//			if(num==rev) {
//				sum+=num;
//				count++;
//				if(count==50) {
//					System.out.println(sum/x);
//					break;
//				}
//			}
//		}
		int row =7;
		int k=1;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=i;) {
				if(k==reverse(k)) {
					System.out.print(k+" ");
					j++;
				}
				k++;
//				while(!(k==reverse(k))) {
//					k++;
//					System.out.println(k+++" ");
//					
//				}
					
			}
			System.out.println();
		}

	}

}
