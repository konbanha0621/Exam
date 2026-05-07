package bean;

import java.io.Serializable;

public class Teacher extends User implements Serializable {
	private String id ;
	private String password ;
	private String name ;
	private School School ;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public School getSchool() {
		return School;
	}
	public void setSchool(School school) {
		School = school;
	}
	
}
