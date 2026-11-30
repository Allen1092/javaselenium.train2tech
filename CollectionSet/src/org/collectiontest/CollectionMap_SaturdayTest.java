package org.collectiontest;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class CollectionMap_SaturdayTest {
public static void main(String[] args) {
	
	//Q8. Create HashMap and insert values and prnt all keys using keySet().
	
	Map<Integer, String> m1 = new HashMap<Integer, String>();
	m1.put(101, "Java");
	m1.put(102, "Python");
	m1.put(103, "Selenium");
	m1.put(104, "SQL");
	
//	Set<Integer> i = m1.keySet();
//	System.out.println(i);
//	System.out.println(m1.keySet());
//	
//	System.out.println("------------------");
	
	//Q9. Create LinkedHashMap and insert five key-values pairs and print using entrySet() and for each loop.
	
	Map<Integer, String> m2 = new LinkedHashMap<Integer, String>();
	m2.put(101, "Javascript");
	m2.put(102, "Playwright");
	m2.put(103, "Typescript");
	m2.put(104, "git");
	m2.put(105, "Jira");
	
//	Set<Entry<Integer,String>> e1 = m2.entrySet(); 
//	System.out.println(e1);
//	System.out.println(m2.entrySet());
//	
//	System.out.println("-------------------");
//	
//	for(Entry<Integer,String> s1 :e1) {
//		System.out.println(s1);
//	}
	
	
	//Q10. Create HashMap and perform put(),get(),containsKey(),containsValue(),remove(),KeySet(),entryset() methods
	
	Map<Integer, String> m3 = new HashMap<Integer, String>();
	m3.put(101, "Java");
	m3.put(102, "Python");
	m3.put(103, "Selenium");
	m3.put(104, "SQL");
	
//	System.out.println(m3.get(101));
//	System.out.println(m3.containsKey(104));
//	System.out.println(m3.containsValue("Selenium"));
//	System.out.println(m3.remove(102));
//	System.out.println(m3);
//	System.out.println(m3.keySet());
//	System.out.println(m3.entrySet());
	
	//Q11. Create TreeMap and insert key in random order and print with entryset() and enchanced for loop.
	
	
	Map<Integer, String> m4 = new TreeMap<Integer, String>();
	m4.put(101, "Java");
	m4.put(104, "Python");
	m4.put(103, "Selenium");
	m4.put(102, "SQL");
	
	Set<Entry<Integer,String>> i = m4.entrySet();
	System.out.println(i);
	System.out.println("-------------");
	
	System.out.println(m4.entrySet());
	System.out.println("--------------");
	
	for(Entry<Integer,String> a: i) {
		System.out.println(a);
	}
	
}
}

