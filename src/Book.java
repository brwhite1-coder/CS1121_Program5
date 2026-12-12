import java.util.ArrayList;

public class Book {
	
	private int ID;
	private String title;
	private String author;
	private ArrayList<String> keywords;
	
	
	public int getID() {
		return ID;
	}
	
	public void setID(int ID) {
		this.ID = ID;
	}
	
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	
	public String getAuthor() {
		return author;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	
	public ArrayList<String> getKeywords() {
		return keywords;
	}
	
	public void setKeywords(ArrayList<String> keywords) {
		this.keywords = keywords;
	}
	
	public Book() {
		
	}
	
	public Book(int ID,
				String title, 
				String author, 
				ArrayList<String> keywords) {
		this.setID(ID);
		this.setTitle(title);
		this.setAuthor(author);
		this.setKeywords(keywords);
	}
	
}
