package sec01.exam04;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetExample {
	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		
		set.add("Java");
		set.add("JDBC");
		set.add("Servlet/JSP");
		set.add("Java");
		set.add("iBATIS");
		
		int size = set.size();
		System.out.println("총 객체 수: "+size);
		
		Iterator<String> iterator = set.iterator();
		while (iterator.hasNext()) { // 객체에 담긴 수 만큼 리 
			String element = iterator.next();
			System.out.println("\t"+element);
		}
		
		set.remove("JDBC");
		set.remove("iBATIS");
		
		System.out.println("총 객체 수:"+ set.size()); // JDBC, iBATIS제거 후 객체수
		
		iterator = set.iterator();
		for (String element : set) {
			System.out.println("\t" + element);
		}
		
		set.clear();
		if (set.isEmpty()) {System.out.println("비어 있음.");}
	}
}
