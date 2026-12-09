package String;


import java.util.HashSet;
import java.util.Set;

public class NOtRepeatedSubString {
	public static int notRepeated(String s) {
		Set<Character> set =new HashSet<>();
		for(int i=0;i<s.length();i++) {
			if(set.contains(s.charAt(i)))
			set.add(s.charAt(i));
		}
		System.out.println(set);
		return 0;
	}

	public static void main(String[] args) {
		String s="abcabcbb";
		int res=notRepeated(s);
	

	}

}
