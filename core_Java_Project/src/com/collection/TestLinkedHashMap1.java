package com.collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
//LinkedHashMap ->follows insertions only ... no hashtable
public class TestLinkedHashMap1 {

	public static void main(String[] args) {
		 Map<String,String> m=new LinkedHashMap<>();
		 System.out.println("****** Map ********");
		    m.put("s4","rajesh");
            m.put("s1","suresh");
            m.put("s3","rajesh");
            m.put("s2","ramesh");
            System.out.println(m);
            
            System.out.println("******* After Set ********");
            Set<Entry<String,String>>entry=m.entrySet();
            Iterator<Entry<String,String>> it=entry.iterator();
            while(it.hasNext()) {
            	System.out.println(it.next());
            }
             
	}

}
