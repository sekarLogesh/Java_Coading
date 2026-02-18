package F17;

public class Book {

private int  book_number;
private String book_name;
private long book_cost;
public Book(int book_number, String book_name, long book_cost) {
	
	this.book_number = book_number;
	this.book_name = book_name;
	this.book_cost = book_cost;
}
@Override
public String toString() {
	return "Book [book_number=" + book_number + ", book_name=" + book_name + ", book_cost=" + book_cost + "]";
}
public int getBook_number() {
	return book_number;
}
public void setBook_number(int book_number) {
	this.book_number = book_number;
}
public String getBook_name() {
	return book_name;
}
public void setBook_name(String book_name) {
	this.book_name = book_name;
}
public long getBook_cost() {
	return book_cost;
}
public void setBook_cost(long book_cost) {
	this.book_cost = book_cost;
}



}
