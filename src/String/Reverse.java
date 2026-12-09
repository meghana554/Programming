package String;

public class Reverse {
	
	public static String reverse(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			res=s.charAt(i)+res;
			
		}
		return res;
	}
	public static String upper(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			if(i==0) {
				res+=(char)(s.charAt(i)-32);
			}
			else {
				res+=s.charAt(i);
			}
			
		}
		return res;
	}
	public static String reverse_upper(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			if(i==0 || i==s.length()-1) {
				res=(char)(s.charAt(i)-32)+res;
			}
			else {
				res=s.charAt(i)+res;
			}
			
		}
		return res;
	}

	
	
	public static void main(String[] args) {
		String s="dhee coding lab";
		String [] res=s.split(" ");
		for(int i=0;i<res.length;i++) {
//			System.out.print(res[i]+" ");
			System.out.print(reverse(res[i])+" ") ;
			
		}
		
		System.out.println();
		for(int i=res.length-1;i>=0;i--) {
			System.out.print(res[i]+" ");	
		}
		
		System.out.println();
		for(int i=0;i<res.length;i++) {
			System.out.print(upper(res[i])+" ");		
		}
		System.out.println();
		for(int i=0;i<res.length;i++) {
			System.out.print(reverse_upper(res[i])+" ");		
		}
		
		System.out.println();
		for(int i=res.length-1;i>=0;i--) {
			String s1=(reverse(res[i]));
			System.out.print(upper(s1)+" ");
		}

		

	}

}
