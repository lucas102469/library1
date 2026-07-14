package Management;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LibraryService ls = new LibraryService();
		
		Scanner s = new Scanner(System.in);
		boolean b = true;
		
		while(b) {
			System.out.println("0. 종료");
			System.out.println("1. 도서 추가");
			System.out.println("2. 도서 제거");
			System.out.println("3. 도서 검색");
			System.out.println("4. 도서 목록");
			System.out.println("5. 도서 대출");
			System.out.println("6. 도서 반납");
			System.out.println("7. 학생 추가");
			System.out.println("8. 학생 삭제");
			System.out.println("9. 학생 검색");
			System.out.println("10. 학생 목록");
			System.out.print("무슨 기능을 사용하시겠습니까? ");
			int num = s.nextInt();
			
			switch(num) {
				case 0:
					b = false;
					System.out.println("종료하였습니다.");
					break;
				case 1:
					ls.addBook();
					break;
				case 2:
					ls.removeBook();
					break;
				case 3:
					ls.searchBook();
					break;
				case 4:
					ls.bookList();
					break;
				case 5:
					ls.checkout();
					break;
				case 6:
					ls.returnBook();
					break;
				case 7:
					ls.addStudent();
					break;
				case 8:
					ls.removeStudent();
					break;
				case 9:
					ls.searchStudent();
					break;
				case 10:
					ls.studentList();
					break;
				default:
					System.out.println("숫자를 잘못 입력하셨습니다.");
					break;
			}
		}
	}

}
