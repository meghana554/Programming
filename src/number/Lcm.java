package number;

public class Lcm {
	public static int find_lcm(int a,int b) {
		int lcm=0;
		for(int i=Math.max(a, b); i<=a*b; i++) {
			if(i%a==0 && i%b==0) {
				lcm=i;
			}
		}
		return lcm;
	}

	public static void main(String[] args) {
		int a=7;
		int b=9;
		
		System.out.println(find_lcm(a, b));

	}

}
