package org.collectionset;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Collection_Map {
public static void main(String[] args) {
	
	// in Map we use put, it allow key value pair. first generic datatype is key and second generic datatype is value
	// linkedhashMap allow duplicates and null, print last duplicate & null value in key and print all duplicate and null in value, 
	// allow null in both key and value.
	// printing order firstinfirstout
	
	Map<String,Integer> m = new LinkedHashMap<>();
	m.put("Allen", null);
	m.put("Allen", 10);
	m.put("Ben", 10);
	m.put("chris", 30);
	m.put("david", 40);
	m.put("Enoch", null);
	m.put(null, 50);
	m.put(null, 60);
	
	System.out.println(m);
	System.out.println("-----------------------------");
	
	// HashMap allow duplicates and null, print last duplicate & null value in key and print all duplicate and null in value,
	// printing order is random
	
	Map<String,Integer> m1 = new HashMap<>();
	m1.put("Allen", null);
	m1.put("Allen", 10);
	m1.put("Ben", 20);
	m1.put("chris", 30);
	m1.put("david", 40);
	m1.put("Enoch", null);
	m1.put(null, 50);
	
	System.out.println(m1);
	System.out.println("-----------------------------");
	
	// TreeMap allow duplicates and print last duplicate value but not allow single null in key and print all duplicate and null in value,
	// printing order is ascending
	
	Map<String,Integer> m2 = new TreeMap<>();
	m2.put("Allen", null);
	m2.put("Allen", 10);
	m2.put("Ben", 20);
	m2.put("chris", null);
	m2.put("david", 40);
	m2.put("Enoch", null);
	//m2.put(null, 50);
	
	System.out.println(m2);
	System.out.println("-----------------------------");
	

	// Hashtable allow duplicates and print last duplicates in key and print all duplicates in value,.
	// single null not allowed in key and value.
	// printing order is random
	
	Map<String,Integer> m3 = new Hashtable<String, Integer>();
	m3.put("Allen", 5);
	m3.put("Allen", 10);
	m3.put("Ben", 10);
	m3.put("chris", 30);
	m3.put("david", 40);
	//m3.put("Enoch", null);
	//m2.put(null, 50);;
	
	System.out.println(m3);
	
}
}
