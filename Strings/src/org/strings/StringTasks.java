package org.strings;

public class StringTasks {
//	static String a = "hello";
//	static String rev = " ";
	
public static void main(String[] args) {
	
	// ****Task: Reverse String****
	
//	String a = "hello";
//    String rev = " ";
//	 for(int i= a.length()-1;i>=0;i--) {
//		 rev += a.charAt(i);
//	 }
//	 System.out.println(rev);
	
	
	// ****Task: Count Vowels****
	
//	String name = "Hello World";
//	int count = 0;
//	
//	for(int i=0; i<name.length(); i++) {
//		if(name.charAt(i)== 'a'|| name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o' || name.charAt(i)=='u') {
//			count++;
//		}
//	}
//	System.out.println("No of Vowels is: "+count);
	
	
	//****Task: Check Palindrome****
	
//	String word = "madam";
//	String rev = "";
//	
//	for(int i=word.length()-1; i>=0; i--) {
//		rev += word.charAt(i);
//	}
//	System.out.println(rev);
//	
//	if(rev.equals(word)) {
//		System.out.println("Its Palindrome");
//	}else {
//		System.out.println("Not Palindrome");
//	}
	
	//****Task: UpperCase****
	
//	String a = "java";
//	System.out.println("Before "+a+" "+"After "+ a.toUpperCase());
	
	//****Task: Count Words in sentence****
	
//	String word = "java is fun to learn";
//	String res[] = word.split(" ");
//	int count = 0;
//	
//	for(int i=0; i<res.length; i++) {
//	count++;
//	}
//	System.out.println("No of word is: "+count);
	
	//****Task is Replace the Character****
	
//	String name = "Banana";
//	String res = name.replace('a', 'o');
//	System.out.println(res);
	
	//****Task is Remove Spaces from String****
	
//	String a = "java is programming language";
//	String res = a.replaceAll(" ", "");
//	System.out.println("Before: "+a);
//	System.out.println("After: "+res);
	
	//****Task is: Count thr words without using length() inbuilt method****
	
//	String name = "Hello";
//	int count = 0;
//	
//	for(char a : name.toCharArray()) {
//		count++;
//	}
//	System.out.println(count);
	
	
	//****Print each Character on new line****
	
//	String Name = "java";
//	
//	for(int i=0; i<Name.length(); i++) {
//		System.out.println(Name.charAt(i));
//	}
	
	
	//****Count Consonants****
	
//	String Name = "java programming";
//	int count = 0;
//	
//	for(int i=0; i<Name.length(); i++) {
//		if(Name.charAt(i) != 'a' && Name.charAt(i) != 'e' && Name.charAt(i) != 'i' && Name.charAt(i) != 'o' && Name.charAt(i) != 'u' ) {
//			count ++;
//		}
//	}
//	System.out.println("Count of consonant is :"+count);
	
	//****Check String contains Substring****
	
//	String name = "java programming";
//	String sub = "gram";
//	boolean result = name.contains(sub);
//	System.out.println("Substring found: "+ result);
	
	
	//****Compare 2 Strings****equal() string method is case sensitive
	
//	String name1 = "Hello";
//	String name2 = "hello";
//	System.out.println(name1.equals(name2));
	
	
	//****Convert first letter to uppercase****
	
//	String name = "java programming";
//	String res = name.replace("j", "J").replace("p", "P");
//	System.out.println(res);

//	String name = "java programming is so easy to learn";
//	String res[] = name.split(" ");
//	String result =" ";
//	for(String b:res) {
//		String first = b.substring(0,1).toUpperCase();
//		String remains = b.substring(1);
//		result += first+remains+" "; 
//	}
//	
//	System.out.println(result);
	
	
	//****
	
	int[] a = {10,20,30};
	
	System.out.println(a.length);
	
}	
}
