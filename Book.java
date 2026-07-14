package Management;

public class Book {
	private String bName;
	private String author;
	private String bLocation;
	private boolean checkout = true;
	
	public String getbName() {
		return bName;
	}
	public void setbName(String bName) {
		this.bName = bName;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getbLocation() {
		return bLocation;
	}
	public void setbLocation(String bLocation) {
		this.bLocation = bLocation;
	}
	public boolean isCheckout() {
		return checkout;
	}
	public void setCheckout(boolean checkout) {
		this.checkout = checkout;
	}
	
	public String toString() {
		return "도서이름은 : " + bName + ", 도서 저자는 " + author;
	}
}
