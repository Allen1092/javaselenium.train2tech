package org.collectiontest;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class CollectionSet_SaturdayTest {
public static void main(String[] args) {
	
	//Q4. Create HashSet and insert values and print using enhanced for loop
	
	Set <Integer> s = new HashSet<Integer>(); //random print order and print duplicates as single value
	s.add(10);
	s.add(20);
	s.add(10);
	s.add(30);
	s.add(20);
	s.add(40);
	
//	for(int a:s) {
//		System.out.println(a);
//	}
//	
//	System.out.println("---------------");
	
	//Q5. Create LinkedHashSet and insert values and print using enhanced for loop
	
	Set <Integer> s1 = new LinkedHashSet<Integer>(); //insertion print order and print duplicates as single value
	s1.add(50);
	s1.add(20);
	s1.add(10);
	s1.add(40);
	s1.add(20);
	s1.add(30);
	
//	for(int b:s1) {
//		System.out.println(b);
//	}
//	
//	System.out.println("------------------");
	
	//Q6. Create TreeSet and insert values and print using enhanced for loop
	//Ascending print order and allow only similar datatype so we use generic and print duplicates as single value
	
	Set <Integer> s2 = new TreeSet<Integer>(); 
	s2.add(50);
	s2.add(20);
	s2.add(10);
	s2.add(40);
	s2.add(20);
	s2.add(30);
	
//	for(int c:s2) {
//		System.out.println(c);
//	}
	
	//Q7. Create 2 LinkedHashSet and perform addAll(),removeAll(),retainAll(),clear() methods.
	
	Set <Integer> m1 = new LinkedHashSet<Integer>(); //insertion print order and print duplicates as single value
	m1.add(10);
	m1.add(20);
	m1.add(30);
	m1.add(40);
	
	Set <Integer> m2 = new LinkedHashSet<Integer>(); //insertion print order and print duplicates as single value
	m2.add(30);
	m2.add(40);
	m2.add(50);
	m2.add(60);
	
//	m1.addAll(m2);
//	System.out.println(m1);
//	System.out.println("--------------");
//	
//	m1.removeAll(m2);
//	System.out.println(m1);
//	System.out.println("----------------");
	
	m1.retainAll(m2);
	System.out.println(m1);
	System.out.println("-----------------");
	
	m1.clear();
	System.out.println(m1);
	
	m2.clear();
	System.out.println(m2);
	
}
}

