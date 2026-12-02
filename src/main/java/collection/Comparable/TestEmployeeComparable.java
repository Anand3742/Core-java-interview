package collection.Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployeeComparable {

	public static void main(String[] args) {

		List list = new ArrayList();

		list.add(new Employee(1, "Anand", "BCA"));
		list.add(new Employee(2, "Aanand", "BCA"));
		list.add(new Employee(3, "ankit", "BPT"));
		list.add(new Employee(4, "choudhary", "BBA"));

		Collections.sort(list);
//		 Collections.shuffle(list);

		for (Object o : list) {

			System.out.println(o);
		}
	}

}