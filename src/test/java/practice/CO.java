package practice;

import java.util.ArrayList;

public class CO {
	
	public static void main(String[] args) {
		
	ArrayList<Integer> ar = new ArrayList<>();
		
		//System.out.println(ar.);
		ar.add(4);
		ar.add(5);
		ar.add(6);
	System.out.println(ar);
	ArrayList<Integer> ar1 = new ArrayList<>();
	ar1.add(7);
	ar1.add(8);
	ar1.add(0, 10);
	System.out.println(ar1.isEmpty());
      ar1.addAll(ar);
      System.out.println(ar1);
	}

}
