package String;

public class Case {
	public static String Uppercase(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>=97 && ch<=122) {
				int ascii=ch-32;
				char n_ch=(char)(ascii);
				res+=n_ch;
			}
			else {
				res+=ch;
			}
			
			
		}
		return res;
	}
	
	public static String Lowercase(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch<=90 && ch>=65) {
				int ascii=ch+32;
				char n_ch=(char)(ascii);
				res+=n_ch;
			}
			else {
				
				res+=ch;
			}
		}
		return res;
	}
	
	public static String swapp(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch<=90 && ch>=65) {
				int asci=ch+32;
				char n_ch=(char)(asci);
				res+=n_ch;
			}
			else {
				int asci=ch-32;
				char n_ch=(char)(asci);
				res+=n_ch;
			}
		}
		return res;
	}
	
	
	public static String condition(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch<=90 && ch>=65) {
				int asci=ch+32;
				char n_ch=(char)(asci);
				res+=n_ch;
			}
			else if(ch<=122 && ch>=97) {
				int asci=ch-32;
				char n_ch=(char)(asci);
				res+=n_ch;
			}
			else if(ch==32) {
				res=res;
			}
			else {
				res+=" ";
			}
		}
		return res;
	}
	
	public static String num(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch<=90 && ch>=65) {
				int asci=ch+32;
				char n_ch=(char)(asci);
				res+=n_ch;
			}
			else if(ch<=122 && ch>=97) {
				int asci=ch-32;
				char n_ch=(char)(asci);
				res+=n_ch;
			}
			else if(ch==32) {
				res=res;
			}
			else if(Character.isDigit(ch)) {
				res+="@";
			}
			else {
				res+=" ";
			}
		}
		return res;
	}

	public static void main(String[] args) {
//		String s="meghana";
//		System.out.println(Uppercase(s));
//		String s1="HELLO";
//		System.out.println(Lowercase(s1));
//		String s2="abcDEF";
//		System.out.println(swapp(s2));
//		String s3="abc@#DEF  xyz";
//		System.out.println(condition(s3));
		String s4="abc234 @#BDR";
		System.out.println(num(s4));
		

	}

}
