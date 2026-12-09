package String;

public class Palindrome {
	public static String reverse(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			res=s.charAt(i)+res;
		}
		return res;
	}
	
	public static String longPalindrome(String s) {
		int max_length=0;
		int start=0;
		int end=0;
		for(int k=0;k<s.length();k++) {
			int i=k;
			int j=k;
			while(i<=0 && j<s.length() && s.charAt(i)==s.charAt(j)) {
				if(j-i+1 > max_length) {
					max_length=j-i+1;
					start=i;
					end=j;
				}
				i--;
				j++;
			}
			i=k;
		    j=k+1;
			while(i<=0 && j<s.length() && s.charAt(i)==s.charAt(j)) {
				if(j-i+1 > max_length) {
					max_length=j-i+1;
					start=i;
					end=j;
				}
				i--;
				j++;
			}
		}
		return s.substring(start, end+1);
	}

	public static void main(String[] args) {
		String s="hello";
		int length=0;
		String res="";
		for(int i=0;i<s.length();i++) {
			String s1="";
			int l=0;
			for(int j=i;j<s.length();j++) {
				s1+=s.charAt(j);
				l++;
				if(s1.equals(reverse(s1))) {
//					System.out.println(s1);
					if(l>length) {
						length=l;
						res=s1;
						
					}
				}
				
			}
		}
		System.out.println(length);
		System.out.println(res);

	}

}
