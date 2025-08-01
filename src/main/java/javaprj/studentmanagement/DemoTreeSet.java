package javaprj.studentmanagement;

import java.util.TreeSet;

public class DemoTreeSet {

	public static void main(String[] args) {
		TreeSet<String> str=new TreeSet<String>();
		str.add("Joe");
		str.add("Bob");
		str.add("Mahek");
		str.add("Rahul");
		str.add("Joe");
		System.out.println(str);
	}

}
