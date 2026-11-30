package collection.Comparator;

import java.util.Comparator;
import java.util.jar.Attributes.Name;

public class EmployeeShortByIdName implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		
		if(o1.getId() == o2.getId()) {
			return o1.name.compareTo(o2.getName());
			
		}
		return o1.getId() - o2.getId();
	}

}
