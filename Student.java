package Sep27;

public class Student {
	int id;
	String name;
	double marks;

	Student() {
		this.id = 0;
		this.name = "Unknown";
		this.marks = 0.0;
	}

	Student(int id, String name, double marks) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	Student(Student s) {
		this.id = s.id;
		this.name = s.name;
		this.marks = s.marks;
	}

	public void display() {
		System.out.println("ID :" + id + ", Name : " + name + ",Marks : " + marks);
	}

	public static void main(String[] args) {
		Student s1 = new Student(101, "Swapnil", 70.6);
		s1.display();
		Student s2 = new Student(s1);
		s2.display();

	}

}
