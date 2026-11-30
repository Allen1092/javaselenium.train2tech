package org.collectiontest;

import java.util.ArrayList;
import java.util.List;

public class CollectionList_SaturdayTest {
public static void main(String[] args) {
	
	//Q1. Create ArrayList and insert 10,20,30,40,50 and print values using forloop and for each loop.
	
//	List <Integer>l1 = new ArrayList<Integer>();
//	l1.add(10);
//	l1.add(20);
//	l1.add(30);
//	l1.add(40);
	
//	for(int i=0; i<l1.size(); i++) {
//		System.out.println(l1.get(i));
//	}
//	System.out.println("----------------------");
//	for(int a : l1) {
//		System.out.println(a);
//	}
	
	//Q2. Create 2 ArrayList and perform addAll(),removeAll(),retainall() and clear methods.
	
//	List <Integer>l2 = new ArrayList<Integer>();
//	l2.add(30);
//	l2.add(40);
//	l2.add(50);
//	l2.add(60);
	
//	l1.addAll(l2); // add both
//	System.out.println(l1);
//	System.out.println("----------------------");
	
//	l1.removeAll(l2); //reove l2 values and common values in both
//	System.out.println(l1);
//	System.out.println("----------------------");
	
//	l1.retainAll(l2);
//	System.out.println(l1);
//	System.out.println("----------------------");
	
//	l1.clear();
//	l2.clear();
//	System.out.println(l1);
//	System.out.println(l2);
	
	//Q3. Create ArrayList and perform get(),indexof(),lastindexof(),contains(),remove(),size().
	
	List <Integer>l1 = new ArrayList<Integer>();
	l1.add(10);
	l1.add(20);
	l1.add(30);
	l1.add(40);
	
	List <Integer>l2 = new ArrayList<Integer>();
	l2.add(30);
	l2.add(40);
	l2.add(50);
	l2.add(60);
	
	System.out.println(l1.get(1));
	System.out.println(l1.get(3));
	System.out.println(l1.indexOf(10));
	System.out.println(l2.lastIndexOf(60));
	System.out.println(l1.contains(30));
	System.out.println(l2.contains(70));
	System.out.println("--------------------");
	System.out.println(l1.remove(3));
	System.out.println(l1);
	
	System.out.println("-----------------");
	System.out.println(l1.size());
	System.out.println(l2.size());
	
}
}
