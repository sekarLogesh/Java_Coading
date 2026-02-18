package F17_2;

public class Student {
	private long studentid;
	private String studentname;
	private long studentmark;
	public Student(long studentid, String studentname, long studentmark) {
		
		this.studentid = studentid;
		this.studentname = studentname;
		this.studentmark = studentmark;
	}
	public long getStudentid() {
		return studentid;
	}
	public void setStudentid(long studentid) {
		this.studentid = studentid;
	}
	public String getStudentname() {
		return studentname;
	}
	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}
	public long getStudentmark() {
		return studentmark;
	}
	public void setStudentmark(long studentmark) {
		this.studentmark = studentmark;
	}
	@Override
	public String toString() {
		return "Student [studentid=" + studentid + ", studentname=" + studentname + ", studentmark=" + studentmark
				+ "]";
	}
	


}
