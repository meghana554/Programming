package number;

public class timeComplexity extends Exception {

	public static void main(String[] args) {
		int num=36;
		for(int i=1;i<=Math.sqrt(num);i++) {
			if(num%i==0) {
				System.out.println(i);
			}
		}
		for(int i= (int)Math.sqrt(num)-1; i>=1; i--) {
			if(num%i==0 && num/i !=i) {}	
			if(num%i==0) {
				System.out.println(num/i);
			}
		}
	}

}
