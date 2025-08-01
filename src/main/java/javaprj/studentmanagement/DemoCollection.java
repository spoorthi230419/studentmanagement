package javaprj.studentmanagement;

import java.util.ArrayList;

public class DemoCollection {

	public static void main(String[] args) {
	  ArrayList<Integer> num=new ArrayList<Integer>();
	  num.add(100);
	  num.add(25);
	  num.add(45);
	  num.add(19);
	  num.add(23);
	  System.out.println(num);
      System.out.println(num.get(2));
      num.addFirst(01);
      System.out.println(num);
      num.addLast(4);
      System.out.println(num);
      num.add(3, 7);
      System.out.println(num);
      num.remove(5);
      System.out.println(num);
	}

}
