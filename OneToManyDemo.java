import java.util.*;
class Employee{
	int id;
	String name;
	Employee(int id, String name){
		this.id = id;
		this.name = name;
	}
}
class Department{
	int deptId;
	String deptName;
	List<Employee> emplst;
	Department(int did, String dname, List<Employee> emplst){
		this.deptId = did;
		this.deptName = dname;
		this.emplst = emplst;
	}
}
public class OneToManyDemo{
	public static void main(String[] args){
		Employee e1 = new Employee(1, "Pundlik");
		Employee e2 = new Employee(2, "Chintu");
		List<Employee> emplst = new ArrayList<Employee>();
		emplst.add(e1);
		emplst.add(e2);
		Department dept = new Department(101, "Cse", emplst);
		System.out.println("Department: " + dept.deptName);
		for(Employee e:dept.emplst){
			System.out.println(e.id + " " + e.name);
		}
	}
}