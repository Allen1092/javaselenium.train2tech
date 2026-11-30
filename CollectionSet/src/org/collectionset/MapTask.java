package org.collectionset;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapTask {
public static void main(String[] args) {
	
	Map<String,Integer> m = new LinkedHashMap<>();
	m.put("Allen", null);
	m.put("Allen", 10);
	m.put("Ben", 10);
	m.put("chris", 30);
	m.put("david", 40);
	m.put("Enoch", null);
	m.put(null, 50);
	m.put(null, 60);
	System.out.println("m is: "+ m);
	System.out.println("-----------------------------");
	
	Map<String,Integer> m1 = new HashMap<>();
	m1.put("Allen", null);
	m1.put("Allen", 10);
	m1.put("Ben", 20);
	m1.put("chris", 30);
	m1.put("david", 40);
	m1.put("Enoch", null);
	m1.put(null, 50);
	System.out.println("m1 is: "+ m1);
	System.out.println("-----------------------------");
	
	//containskey() method:
	
	System.out.println(m.containsKey("Ben"));
	System.out.println("-----------------------------");
	
	//containsvalue() method:
	
	System.out.println(m1.containsValue(50));
	System.out.println("-----------------------------");
	
	//remove() method:
	
	m1.remove("Enoch", null);
	System.out.println("m1 after remove: "+ m1);
	System.out.println("-----------------------------");
	
	Map<Integer,String> m4 = new LinkedHashMap<>();
	m4.put(null, "Dinesh");
	m4.put(10, "Allen");
	System.out.println(m4);
	
	//get() method: in get, value getting by passing the key, so in varaiable we getting value so we give value datatype
	
	String s = m4.get(null);
	System.out.println(s);
	System.out.println(m4.get(10));
	System.out.println("-----------------------------");
	
	//keySet() method: return only keys, display the keys only and its return type is set
	
	Set<Integer> k = m4.keySet();
	System.out.println(k);
	System.out.println("-----------------------------");
	
	//entrySet() method: returns key value pair, get all entries from map
	//Entry means represent one key-value pair
	//Map.Entry<key,value> = represent each entry has datatype key and datatype value
	
	System.out.println(m1.entrySet());
	
	Set<Map.Entry<String,Integer>> e = m1.entrySet();
	System.out.println(e);
	
	System.out.println("-----------------------------");
	
	//getkey and getvalue methods:
	
	for(Entry<String, Integer> rr : m1.entrySet()) {
		System.out.println(rr.getKey());
		//System.out.println(rr.getKey()+" "+rr.getValue());
		
	}
	
	for(Map.Entry<String, Integer> rr : m1.entrySet()) {
		System.out.println(rr.getValue());
		
	}
	
}
}
