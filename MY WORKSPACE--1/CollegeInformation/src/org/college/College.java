package org.college;

public class College {
	private void collegeName() {
		System.out.println("College Name is Mepco");
	}
	private void CollegeCode() {
		System.out.println("College code is 123");
	}
	private void CollegeRank() {
		System.out.println("College Rank is 5");
	}
	public static void main(String[] args) {
		College c=new College();
		c.collegeName();
		c.CollegeCode();
		c.CollegeRank();
		Student s=new Student();
		s.studentName();
		s.studentID();
		s.studentDept();
		Hostel h=new Hostel();
		h.hostelName();
		Dept d=new Dept();
		d.deptName();
	}
}
