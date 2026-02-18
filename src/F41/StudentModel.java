package F41;

public class StudentModel {
	private int Student_id;
	private String Studentname;
	private String Student_course;
	private int Student_mark;
	public StudentModel(int student_id, String studentname, String std_course, int student_mark) {
		
		Student_id = student_id;
		Studentname = studentname;
		Student_course = std_course;
		Student_mark = student_mark;
	}
	public int getStudent_id() {
		return Student_id;
	}
	public void setStudent_id(int student_id) {
		Student_id = student_id;
	}
	public String getStudentname() {
		return Studentname;
	}
	public void setStudentname(String studentname) {
		Studentname = studentname;
	}
	public String getStudent_course() {
		return Student_course;
	}
	public void setStudent_course(String student_course) {
		Student_course = student_course;
	}
	public int getStudent_mark() {
		return Student_mark;
	}
	public void setStudent_mark(int student_mark) {
		Student_mark = student_mark;
	}
	@Override
	public String toString() {
		return "StudentModel [Student_id=" + Student_id + ", Studentname=" + Studentname + ", Student_course="
				+ Student_course + ", Student_mark=" + Student_mark + "]";
	}
	

}
