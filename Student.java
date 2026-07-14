package Management;

public class Student {
	private String sName;
	private String sId;
	
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public String getsId() {
		return sId;
	}
	public void setsId(String sId) {
		this.sId = sId;
	}
	
	public String toString() {
		return "학생이름은 : " + sName + ", 학생 아이디는 " + sId;
	}
}
