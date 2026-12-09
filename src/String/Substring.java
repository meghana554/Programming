package String;

public class Substring {

	public static void main(String[] args) {
		String s="hello";
		for(int i=0;i<s.length();i++) {
			for(int j=i;j<s.length();j++) {
				System.out.println(s.substring(i,j+1));
			}
		}
		for(int i=0;i<s.length();i++) {
			String s1="";
			for(int j=i;j<s.length();j++) {
				s1+=s.charAt(j);
				System.out.println(s1);
				
			}
		}

	}

}

