package Sep27;

public class Employee {
	int id;
	String name;
	double salary;

	Employee() {
		this.id = 0;
		this.name = "Unknown";
		this.salary = 0.0;
	}

	Employee(int id) {
		this();
		this.id = id;
	}

	Employee(int id, String name) {
		this(id);
		this.name = name;
	}

	Employee(int id, String name, double salary) {
		 this(id,name);
		this.salary = salary;
	}

	public void display() {
		System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary + " ");

	}

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.display();

		Employee e2 = new Employee(101);
		e2.display();

		Employee e3 = new Employee(102, "Swpanil");
		e3.display();

		Employee e4 = new Employee(103, "Aniket", 50000);
		e4.display();
	}

}
