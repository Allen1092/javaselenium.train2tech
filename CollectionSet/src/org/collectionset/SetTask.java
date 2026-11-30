package org.collectionset;

import java.util.LinkedHashSet;
import java.util.Set;

public class SetTask {
public static void main(String[] args) {
	Set s1 = new LinkedHashSet();
	s1.add("allen");
	s1.add('c');
	s1.add(false);
	s1.add(10);
	s1.add(20);
	System.out.println(s1);
	
	System.out.println("----------------------------");
	
	System.out.println(s1.size()); // print size of s1 set
	
	System.out.println("----------------------------");
	
	Set s2 = new LinkedHashSet();
	s2.add('c');
	s2.add(10);
	s2.add(20);
	s2.add(30);
	s2.add(40);
	s2.add(50);
	System.out.println(s2);
	
	System.out.println("----------------------------");
	
	s2.remove(40); // remove the value we given as argument in remove method
	System.out.println(s2);
	
	System.out.println("----------------------------");
	
//	s1.addAll(s2); // add both set unique values if duplicate take as single value
//	System.out.println(s1);
	
	System.out.println("----------------------------");
	
//	s1.removeAll(s2); // remove all s2 values and also remove the common values of s2 values in s1
//	System.out.println(s1);
	
	System.out.println("----------------------------");
	
//	s1.retainAll(s2); // give common values in both set
//	System.out.println(s1);

}
}
