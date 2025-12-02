package spring.core.autowirin10.exampls;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {

	private int id;
	private String name;
	@Autowired
	private Address address;

	@Autowired
	private Subjects subjects;
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

//	public Address getAddress() {
//		return address;
//	}
//
//	public void setAddress(Address address) {
//		this.address = address;
//	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", address=" + address + ", subjects=" + subjects + "]";
	}

	public void display() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(address);
		System.out.println(subjects);

	}

	public Subjects getSubjects() {
		return subjects;
	}

	public void setSubjects(Subjects subjects) {
		this.subjects = subjects;
	}
}
