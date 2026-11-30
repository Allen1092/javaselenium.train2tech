package org.collectionset;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Collection_Set {
public static void main(String[] args) {
	
	// linkedhashset take duplicates as single value eg oit has 3 ram, ram, ram but i take as one ram
	// printing order firstinfirstout
	
	Set <Object> s1 = new LinkedHashSet <Object> (); 
	s1.add("ram");
	s1.add("ram");
	s1.add(11);
	s1.add('m');
	s1.add(false);
	s1.add(10);
	s1.add(20);
	s1.add(30);
	System.out.println(s1);	
	System.out.println("-----------------------------------------");
	
	// Hashset take duplicates as single value eg oit has 3 ram, ram, ram but i take as one ram
	// random order
	
    Set<Object> s2 = new HashSet <Object> ();
	s2.add("ram");
	s2.add("ram");
	s2.add(11);
	s2.add('m');
	s2.add(false);
	s2.add(10);
	s2.add(20);
	s2.add(30);
	System.out.println(s2);	
	System.out.println("-----------------------------------------");
	
	//TreeSet - it wont support dissimilar datatype throw error, also we need to use generic <> and give datatype first letter in caps
	//print order in ascending order even we give in random order
	
	Set<Integer> s3 = new TreeSet<Integer>();
	s3.add(10);
	s3.add(10);
	s3.add(20);
	s3.add(60);
	s3.add(50);
	s3.add(40);
	System.out.println(s3);	
	System.out.println("-----------------------------------------");
	
	for(Object a: s2) { //different datatypes means we use object and in object first letter be in caps
		System.out.println(a);
	}
	System.out.println("-----------------------------------------");
	
	for(int b: s3) { // all datatype is int, so we gave int
		System.out.println(b);
	}
// array index based methods not support in set
// array index based methods support in list
}
}
