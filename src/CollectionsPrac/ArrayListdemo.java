package CollectionsPrac;

import java.util.ArrayList;

public class ArrayListdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> l = new ArrayList();
		l.add("A");
		l.add("B");
		l.add("2");
		l.add("C");
		l.add(null);
		System.out.println(l);
		l.remove(3);
		l.add(3, "D");
		System.out.println(l);
		//l.removeAll(l);
		l.clear();
		System.out.println(l);
		l.clone();
		System.out.println(l);

	}

}
