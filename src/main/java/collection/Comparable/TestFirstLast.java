package collection.Comparable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;


public class TestFirstLast {
	public static void main(String[] args) {
		
		
		ArrayList<FirstLast> l = new ArrayList<FirstLast>	();
		
		l.add(new FirstLast("Axand ", "Choudhary"));
		l.add(new FirstLast("Ankit", "Choudhary"));
		l.add(new FirstLast("amit", "sharma"));
		
		Collections.sort(l);
		for(FirstLast e : l) {
		System.out.println(e);
			
		}
		
	}
	

}
