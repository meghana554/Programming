package String;

import java.util.Arrays;

public class Anagram {
	public static String lowercase(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch<=90 &&ch>=65) {
				int asci=ch+32;
				char n_ch=(char)asci;
				res+=n_ch;
			}
			else {
				res+=ch;
			}
		}
		return res;
	}
	public static char[] tochar(String s) {
		char[]arr=new char[s.length()];
		for(int i=0;i<s.length();i++) {
			arr[i]=s.charAt(i);
		}
		return arr;
		
	}
	
	public static char[] bubblesort(char[]arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]>arr[j+1]) {
					char temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
			}
		}
		return arr;
		
	}
	
	public static boolean compare(char[]arr,char[]brr) {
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
	
	public static boolean anagram(String a ,String b) {
		String s1=lowercase(a);
		String s2=lowercase(b);
		char []arr=tochar(s1);
		char[]brr=tochar(s2);
		bubblesort(arr);
		bubblesort(brr);
		return compare(arr, brr);
		
		
	}

	public static void main(String[] args) {
		String a="Meghana";
		String b="eghamna";
		System.out.println(anagram(a, b));
		
		

	}

}
