package model;

public class Student {
	private int rollno;
	private String name;
	private String clgname;
	private String city;
	private double percentange;	
	
	public Student() {
		
	}
	
	public Student(String name, String clgname, String city, double percentange) {
		super();
		this.name = name;
		this.clgname = clgname;
		this.city = city;
		this.percentange = percentange;
	}

	public Student(int rollno, String name, String clgname, String city, double percentange) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.clgname = clgname;
		this.city = city;
		this.percentange = percentange;
	}
	
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getClgname() {
		return clgname;
	}
	public void setClgname(String clgname) {
		this.clgname = clgname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public double getPercentange() {
		return percentange;
	}
	public void setPercentange(double percentange) {
		this.percentange = percentange;
	}

	@Override
	public String toString() {
		return "Student [rollno=" + rollno + 
				        ", name=" + name + 
				        ", clgname=" + clgname + 
				        ", city=" + city + 
				        ", percentange=" + 
				        percentange + "]";
	}
	
}
