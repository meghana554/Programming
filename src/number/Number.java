package number;
public class Number {
//	       to check perfect number
	public static int checkPerfect(int num) {
		int sum=0;
		for(int i=1; i<num; i++) {
			if(num%i==0) {
				sum+=i;
			}
			
		}
		return sum;
		
	}
//------------------------------------------------------------------------------------------------------------------
//   to print perfect numbers from 1 to 10000	
	public static int printPerfect(int num) {
		int sum=0;
		for(int i=1; i<num; i++) {
			if(num%i==0) {
				sum+=i;
			}
		}
		return sum;
	}
//------------------------------------------------------------------------------------------------------------------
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
		
//		int num=28;
//		int sum=checkPerfect(num);
//	    if(num==sum) {
//			System.out.println("its perfect number");
//		}
//		else {
//			System.out.println("it is not perfect number");
//		}
		
//------------------------------------------------------------------------------------------------------------------		
	    
//		for(int k=1; k<=10000; k++) {
//	    	int num=k;
//	    	int sum=printPerfect(num);
//	    	if(num==sum) {
//	    		System.out.println(num);
//	    	}
//	    	
//	    }
		
//------------------------------------------------------------------------------------------------------------------	    
		
		int num=0;
		int rev=reverse(num);
		System.out.println(rev);
		

        } 
}
