package ListExplanation;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {

	public static void main(String[] args) {
		List<Object> students = new ArrayList<Object>();
		students.add("Nidhi");
		students.add("Sahil");
		students.add("Amar");
		students.add("Badal");
		students.add("Pushpa");
		students.add("Simran");
		students.add("Sahib");
		students.add("Sahib");
		System.out.println(students.size());
		System.out.println(students.get(6)); //Sahib
		System.out.println(students.remove(6)); //Sahib
		System.out.println(students.get(6)); //Sahib
		System.out.println(students.size());


	}

}
