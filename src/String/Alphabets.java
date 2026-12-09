package String;

public class Alphabets {
	public static void getCount(String s) {
		int v_count=0;
		int c_count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a' ||ch =='e'|| ch=='i' ||ch =='o' || ch=='u') {
				v_count++;
			}
			else {
				c_count++;
			}
		}
		System.out.println(v_count);
		System.out.println(c_count);
	}
	
	public static void count(String s) {
		int v=0;
		int c=0;
		int d=0;
		int space=0;
		int sc=0;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>=97 && ch<=122) {
				if(ch=='a' ||ch =='e'|| ch=='i' ||ch =='o' || ch=='u') {
					v++;
				}
				else {
					c++;
				}	
			}
			
			else if(ch>=65 && ch<=90) {
				if(ch=='A' ||ch =='E'|| ch=='I' ||ch =='O' || ch=='U') {
					v++;
				}
				else {
					c++;
				}		
			}
			
			else if(Character.isDigit(ch)) {
				d++;
			}
			
			else if(ch==32) {
				space++;
			}
			
			else {
				sc++;
			}
			
		}
		System.out.println("vowels "+v);
		System.out.println("consonants "+c);
		System.out.println("digit "+d);
		System.out.println("space "+space);
		System.out.println("special character "+sc);
		
	}
	
	public static String swapp(String s) {
		String res="";
		String ss="";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			res=(char)(ch+1)+res;
			
			
		}
		
		return res;
	}

	public static void main(String[] args) {
//		String s1="meghana";
//		getCount(s1);
		
//		String s2="@HellO #99";
//		count(s2);
		String s="ABDEF";
		System.out.println(swapp(s));

	}

}
