package Management;

import java.util.*;
import java.util.function.Function;

public class LibraryService {
	
	ArrayList<Book> books = new ArrayList<Book>();
	ArrayList<Student> students = new ArrayList<Student>();
	Scanner scan = new Scanner(System.in);
	
	//도서 메서드
	public void addBook() { //책 추가 완성
		Book b = new Book();
		
		System.out.print("책 이름은 : ");
		b.setbName(scan.nextLine());

		System.out.print("책 아이디는 : ");
		b.setBookId(scan.nextLine());
		
		System.out.print("책 저자는 : ");
		b.setAuthor(scan.nextLine());
		
		System.out.print("책 위치는 : ");
		b.setbLocation(scan.nextLine());
		
		books.add(b);
	}
	
	public void removeBook() { //도서 삭제 완성
		
		System.out.print("삭제하려는 도서의 이름: ");

		String searchBook =  scan.nextLine();

		Optional<Book> searchResult = findAny(books, s -> s.getBookId(), searchBook);

		if(searchResult.isPresent()) {
			System.out.println(searchResult.get().getBookId() + "가 삭제되었습니다");
			books.remove(searchResult.get());
		} else
			System.out.println("찾으시는 도서는 존재하지 않습니다.");
		
	}
	
	public void searchBook() { //도서찾기 완성
		
		System.out.print("찾으시는 도서의 번호: ");

		String searchBook =  scan.nextLine();

		Optional<Book> searchResult = findAny(books, b -> b.getBookId(), searchBook);

		if(searchResult.isPresent())
			System.out.println(searchResult.get());
		else
			System.out.println("찾으시는 책은 존재하지 않습니다.");
	}
	
	public void bookList() { //도서목록 보기 완성
		for(Book b : books) {
			System.out.println(b);
		}
	}
	
	public void checkout() { //도서 대출 완성

		System.out.print("학번을 입력해주세요 : ");
		String searchStudent =  scan.nextLine();

		Optional<Student> searchResult = findAny(students, s -> s.getsId(), searchStudent);

		if(searchResult.isEmpty()) {
			System.out.println("학생을 먼저 추가하세요.");
			addStudent();
		}

		if (books.isEmpty()) {
			System.out.println("책을 준비 중입니다");
			return;
		}

		bookList();

		System.out.print("찾으시는 도서의 번호: ");

		String searchBook =  scan.nextLine();

		Optional<Book> bSearchResult = findAny(books, b -> b.getBookId(), searchBook);

		if(bSearchResult.isEmpty()) {
			System.out.println("찾으시는 책은 존재하지 않습니다.");
			return;
		}

		if(bSearchResult.get().isCheckout())
			System.out.println("이미 대출중인 도서입니다");
		else {
			System.out.println("도서 대출이 완료되었습니다");
			bSearchResult.get().setCheckout(true);
		}
	}
	
	public void returnBook() { // 도서 반납
		System.out.print("반납하려는 도서의 이름: ");

		String searchBook =  scan.nextLine();

		Optional<Book> searchResult = findAny(books, b -> b.getBookId(), searchBook);

		if(searchResult.isPresent()) {
			System.out.println(searchResult.get().getBookId() + "가 반납되었습니다");
			searchResult.get().setCheckout(false);
		} else
			System.out.println("찾으시는 도서는 존재하지 않습니다.");
	}
	
	//학생 메서드
	public void addStudent() { //학생 추가 완성
		Student s = new Student();
		
		System.out.print("학생 이름은 : ");
		s.setsName(scan.nextLine());
		
		System.out.print("학생 아이디는 : ");
		s.setsId(scan.nextLine());
			
		students.add(s);
	}
	
	public void removeStudent() { //학생 삭제 완성

		System.out.print("삭제하려는 학번 : ");
		String searchStudent =  scan.nextLine();

		Optional<Student> searchResult = findAny(students, s -> s.getsId(), searchStudent);

		if(searchResult.isPresent()) {
			System.out.println(searchResult.get().getsId() + "가 삭제되었습니다");
			students.remove(searchResult.get());
		} else
			System.out.println("찾으시는 학생은 존재하지 않습니다.");
	}
	
	public void searchStudent() { //학생 검색 완성
		
		System.out.print("찾으시는 학번: ");
		String searchStudent =  scan.nextLine();
		
		Optional<Student> searchResult = findAny(students, s -> s.getsId(), searchStudent);
		
		if(searchResult.isPresent())
			System.out.println(searchResult.get());
		else
			System.out.println("찾으시는 학생은 존재하지 않습니다.");
	}
	
	public void studentList() { // 학생 목록
		for(Student s : students) {
			System.out.println(s);
		}
	}

	// 찾기
	<T> Optional<T> findAny(List<T> list, Function<T, String> getId, String inputId) {

		for (T item : list) {
			String id = getId.apply(item);

			if(id.equals(inputId))
				return Optional.of(item);
		}

		return Optional.empty();
	}
}
