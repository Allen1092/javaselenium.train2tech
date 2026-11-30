package org.collectiontest;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CombinedPratical {
public static void main(String[] args) {
	
	// Q12. Create 2 list and convert into list and perform addAll,retainAll,removeAll,clear methods.
	
	List <Integer>l1 = new ArrayList<Integer>();
	l1.add(10);
	l1.add(20);
	l1.add(30);
	l1.add(40);
	l1.add(50);
	
	List <Integer>l2 = new ArrayList<Integer>();
	l2.add(30);
	l2.add(40);
	l2.add(50);
	l2.add(60);
	l2.add(70);
	
	Set <Integer> s1 = new HashSet<Integer>(l1); // in set paranthesis, we have to mention the list name to convert list to set
	System.out.println(s1);
	Set <Integer> s2 = new HashSet<Integer>(l2);
	System.out.println(s2);
	
//	s1.addAll(s2);
//	System.out.println(s1);
	
//	s1.retainAll(s2);
//	System.out.println(s1);
	
	s1.removeAll(s2);
	System.out.println(s1);
	
	
	s1.clear();
	System.out.println(s1);
	
	s2.clear();
	System.out.println(s2);
	
}
}
