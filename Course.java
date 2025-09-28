package Sep27;

import java.util.Arrays;

public class Course {
	int id;
	String name;
	String std[];
	int count = 0;

	Course() {
		this.id = 0;
		this.name = "Unknown";
		this.std = new String[] { "Unknow", "Unknow" };
	}

	Course(int id, String name, String std[]) {

		this.id = id;
		this.name = name;
		this.std = std;
	}

	Course(Course c) {
		this.id = c.id;
		this.name = c.name;
		this.std = c.std;
	}

	public void display() {
		System.out.print("Course ID: " + id + ", Name: " + name + ", Students: " + Arrays.toString(std) + "\n");
	}

	public static void main(String[] args) {
		Course c1 = new Course();
		c1.display();

		String arr[] = { "Swapnil", "Aniket", "Rushi" };
		Course c2 = new Course(101, "JAVA", arr);
		c2.display();

		Course c3 = new Course(c2);
		c3.display();

		arr[0] = "Ajay";
		Course c4 = new Course(c3);
		c4.display();

		arr[0] = "swapnil";
		Course c5 = new Course(c2);
		c5.display();

	}

}
