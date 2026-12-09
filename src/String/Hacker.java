package String;

public class Hacker {
	
	public static int loveLetter(String s) {
		StringBuilder sb=new StringBuilder(s);
		if(s.equals(sb.reverse().toString())) {
			return 0;
		}
		else {
			
			
		}
		return -1;
	}
	public static void main(String[] args) {
		String s="abcd";
		System.out.println(loveLetter(s));
		
	}

}
