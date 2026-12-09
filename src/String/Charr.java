package String;

import java.util.Arrays;

public class Charr {
	public static char  [] converttoarr(String s) {
		char [] arr=new char[s.length()];
		for(int i=0;i<s.length();i++) {
			arr[i]=s.charAt(i);
		}
		return arr;
		
	}
	
	public static boolean comp_array(char[]arr,char[]brr) {
		if(arr.length!=brr.length) {
			return false;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=brr[i]) {
				return false;
			}
		}
		return true;
	}
	
	public static boolean anagram(String a,String b) {
		String s1=a.toLowerCase();
		String s2=b.toLowerCase();
	     char[]arr=a.toCharArray();
	     char[]brr=b.toCharArray();
	     Arrays.sort(arr);
	     Arrays.sort(brr);
	     return Arrays.equals(arr, brr);
	}

	public static void main(String[] args) {
	 String s="meghana";
	char[] res=converttoarr(s);
	System.out.println(Arrays.toString(res));
	char []arr= {'h','e','l','l','o'};
	char[]brr= {'h','e','l','l','o'};
	System.out.println(comp_array(arr, brr));
	String a="cat";
	String b="tac";
	System.out.println(anagram(a, b));
	 

	}

}
