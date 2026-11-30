package collection.Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestComparator {
	
	public static void main(String[] args) {
		
		List list =new ArrayList();
		
		list.add(new Employee(1, "Anand", 5000));
		list.add(new Employee(3, "Anand", 3300));
		list.add(new Employee(2, "Ankit", 100000));
		list.add(new Employee(4, "sharddha", 5000));
		

		EmployeeShortByIdName byName = new EmployeeShortByIdName();

		Collections.sort(list, byName);

		for (Object o : list) {
			System.out.println(o);
		}
		
		System.out.println("==========By Id Name Salary==========");

		EmployeeShortByIdNameSalary byINS = new EmployeeShortByIdNameSalary();

		Collections.sort(list, byINS);

		for (Object o : list) {
			System.out.println(o);
		}


	}

}
