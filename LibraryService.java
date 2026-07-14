package Management;

import java.util.*;

public class LibraryService {
	
	ArrayList<Book> books = new ArrayList<Book>();
	ArrayList<Student> students = new ArrayList<Student>();
	Scanner scan = new Scanner(System.in);
	
	//도서 메서드
	public void addBook() { //책 추가
		Book b = new Book();
		
		System.out.print("책 이름은 : ");
		b.setbName(scan.nextLine());
		
		System.out.print("책 저자는 : ");
		b.setAuthor(scan.nextLine());
		
		System.out.print("책 위치는 : ");
		b.setbLocation(scan.nextLine());
		
		books.add(b);
	}
	
	public void removeBook() { //도서 삭제
		
		System.out.print("삭제하려는 도서의 이름: ");
		
		boolean found = false;
		String searchBook =  scan.nextLine();
		
		Iterator<Book> it = books.iterator();
		
		while(it.hasNext()) {
			Book b = it.next();
			
			if(b.getbName().equals(searchBook)) {
				it.remove();
				found = true;
				System.out.println(b.getbName() + "이 삭제되었습니다.");
				break;
			}
		}
		
		if(!found) 
			System.out.println("삭제하려는 도서는 존재하지 않습니다.");
		
	}
	
	public void searchBook() { //도서찾기
		
		System.out.print("찾으시는 도서의 이름: ");
		
		boolean found = false;
		String searchBook =  scan.nextLine();
		
		for(Book b: books) {
			if(b.getbName().equals(searchBook)) {
				System.out.println(b);
				found = true;
				break;
			} 
		}
		
		if(!found) 
			System.out.println("찾으시는 도서는 존재하지 않습니다.");
	}
	
	public void bookList() { //도서목록 보기
		for(Book b : books) {
			System.out.println(b);
		}
	}
	
	public void checkout() { //도서 대출
		System.out.print("대출하는 학생 이름: ");
				
		boolean foundA = false;
		boolean foundB = false;
		boolean availBook = false;
		Book target = null;
		String searchStudent =  scan.nextLine();
		
		for(Student b: students) {
			if(b.getsName().equals(searchStudent)) {
				foundA = true;
				break;
				
			} 
		}
		
		if(!foundA) 
			System.out.println("학생을 먼저 추가하세요.");
		else {
			System.out.println("대출하고자 하는 도서이름: ");
			String brrowBook =  scan.nextLine();
			
			for(Book b: books) {
				if(b.getbName().equals(brrowBook)) {
					foundB = true;
					availBook = b.isCheckout();
					target = b;
					break;
				} 
			}
			
			if(!foundB) 
				System.out.println("대출하고자 하는 도서는 존재하지 않습니다.");
			else {
				if(!availBook)
					System.out.println("누군가 도서를 대출 중입니다.");
				else {
					System.out.println("도서 대출이 완료되었습니다.");
					target.setCheckout(false);
				}
			}
		}
	}
	
	public void returnBook() { // 도서 반납
		System.out.print("반납하려는 도서의 이름: ");
		
		Book target = null;
		String searchBook =  scan.nextLine();
		
		for(Book b: books) {
			if(b.getbName().equals(searchBook)) {
				target = b;
				break;
			} 
		}
		
		if(target == null) 
			System.out.println("도서 이름을 다시 입력하세요.");
		else {
			System.out.println("도서 반납이 완료되었습니다.");
			target.setCheckout(true);
		}
	}
	
	//학생 메서드
	public void addStudent() { //학생 추가
		Student s = new Student();
		
		System.out.print("학생 이름은 : ");
		s.setsName(scan.nextLine());
		
		System.out.print("학생 아이디는 : ");
		s.setsId(scan.nextLine());
			
		students.add(s);
	}
	
	public void removeStudent() { //학생 삭제
		
		System.out.print("삭제하려는 학생 이름: ");
		
		boolean found = false;
		String searchStudent =  scan.nextLine();
		
		Iterator<Student> it = students.iterator();
		
		while(it.hasNext()) {
			Student s = it.next();
			
			if(s.getsName().equals(searchStudent)) {
				it.remove();
				found = true;
				System.out.println(s.getsName() + "이 삭제되었습니다.");
				break;
			}
		}
		
		if(!found) 
			System.out.println("삭제하려는 학생은 존재하지 않습니다.");
	}
	
	public void searchStudent() { //학생 검색
		
		System.out.print("찾으시는 학생 이름: ");
		
		boolean found = false;
		String searchStudent =  scan.nextLine();
		
		for(Student b: students) {
			if(b.getsName().equals(searchStudent)) {
				System.out.println(b);
				found = true;
				break;
				
			} 
		}
		
		if(!found) 
			System.out.println("찾으시는 학생은 존재하지 않습니다.");
	}
	
	public void studentList() { // 학생 목록
		for(Student s : students) {
			System.out.println(s);
		}
	}

}
