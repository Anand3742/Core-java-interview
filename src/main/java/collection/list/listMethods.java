package collection.list;

import java.util.ArrayList;
import java.util.List;

public class listMethods {

	public static void main(String[] args) {

		List list = new ArrayList();

		list.add('a');
		list.add('b');
		list.add(null);
		list.add(null);
		list.add('c');

		List list2 = new ArrayList();

		list2.add('d');
		list2.add('e');

		System.out.println("list : " + list);
		System.out.println("Sublist: " + list.subList(0, 4));
		System.out.println(list.get(2));
		System.out.println(list.contains('f'));
		System.out.println(list.addAll(list2));
		System.out.println(list.containsAll(list2));
		System.out.println("remove: " + list.remove(2));
		System.out.println(list);
		System.out.println("set: " + list.set(1, 'A'));
		System.out.println(list);

		list.clear();

		System.out.println(list.isEmpty());
		System.out.println(list);

	}

}