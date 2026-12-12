import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * The Library class. Handles storage and retrieval of books.
 * @author Benjamin White
 * @email brwhite1@mtu.edu
 * @date 12/10/2025
 */

public class Library {
	
	// instance variable
	private List<Book> books;
	
	// Constructors
	
	// default constructor
	public Library() {
		this.books = new ArrayList<>();
	}
	
	// Constructor the accepts a list of books
	public Library(List<Book> books) {
		this.books = new ArrayList<>(books);
	}
	
	// main method
	public static void main(String[] args) {
		Library library = new Library();
		int ID = 1;
		String title = "dUnE";
		String author = "Mary Shelley";
		String keyword = "Fantasy";
		
		library.loadBooks("librarybooks.txt");
		List<Book> allBooks = library.getAllBooks();
		
		
		System.out.println("All Books with including ID, Title, Author, and Keywords");
		
		for (int i = 0; i < allBooks.size(); i++) {
			System.out.println(allBooks.get(i).getID());
			System.out.println(allBooks.get(i).getTitle());
			System.out.println(allBooks.get(i).getAuthor());
			System.out.println(allBooks.get(i).getKeywords());
			System.out.println();
		}
		System.out.println();
		System.out.println("Total number of Books in the library");
		System.out.println(allBooks.size());
		System.out.println();
		System.out.println("Getting Book with the ID of " + ID);
		System.out.println(library.getBookById(ID).getTitle());
		System.out.println();
		System.out.println("Displaying all Keywords:");
		List<String> keywords = library.getAllKeywords();
		for (int i = 0; i < keywords.size(); i++) {
			System.out.println(keywords.get(i));
		}
		System.out.println();
		System.out.println("Getting all books by " + author);
		List<Book> authorBooks = library.getAllBooksByAuthor(author);
		for (int i = 0; i < authorBooks.size(); i++) {
			System.out.println(authorBooks.get(i).getTitle());
		}
		System.out.println();
		System.out.println("Getting all Books with the " + keyword + " keyword");
		List<Book> keywordBooks = library.getAllBooksWithKeyword(keyword);
		for (int i = 0; i < keywordBooks.size(); i++) {
			System.out.println(keywordBooks.get(i).getTitle());
		}
		System.out.println();
		System.out.println("Getting all Books with a title like " + title);
		List<Book> titleBooks = library.getAllBooksWithTitleLike(title);
		for (int i = 0; i < titleBooks.size(); i++) {
			System.out.println(titleBooks.get(i).getTitle());
		}
		System.out.println();
		System.out.println("Number of Books before removing a book: " + library.getAllBooks().size());
		Book bookToRemove = library.getBookById(ID);
		library.removeBook(bookToRemove);
		System.out.println("Removing Book with ID " + ID);
		System.out.println("Number of Books after removing a book: " + library.getAllBooks().size());
		
	}
	
	// Methods
	
	/*
	 * This method loads books from a properly formatted file and add them to the Books List
	 * @param A string containing the name of a formatted file contained on the your computer
	 * the file needs to be formatted as follows
	 * ID
	 * Title
	 * Author
	 * Keyword(s)
	 * @return N/A
	 * @throws FileNotFoundException if the file isn't valid
	 */
	public void loadBooks(String fileName) {
		
		try { // checks to see if there is a file to read, continues if there is
			
			// stores the file name and allows the scanner to parse the file
			File file = new File(fileName);
			Scanner input = new Scanner(file);
			
			// find the total number of books in the file
			int numOfBooks = Integer.parseInt(input.nextLine().trim());
			
			// only runs for as long a there is another line to read from
			for (int i = 0; i < numOfBooks; i++) {
				
				// getting the data for each book
				int ID = Integer.parseInt(input.nextLine().trim());
				String title = input.nextLine().trim();
				String author = input.nextLine().trim();
				String keywordLine = input.nextLine();
				
				// converting the keyword String into a String array
				ArrayList<String> keywords = new ArrayList<>();
				String[] keywordArray = keywordLine.split(",");	
				
				// adding each element to the keywords ArrayList
				for (int j = 0; j < keywordArray.length; j++) {				
					keywords.add(keywordArray[j].trim());		
				}
				
				// creates a new book object and adds it to the books List
				Book book = new Book(ID, title, author, keywords);
				books.add(book);	
			}	
			
			// closes the scanner to ensure there are no errors
			input.close();		
			
		 // if there is no file to read informs the user and quits the method
		} catch (FileNotFoundException e) {		
			System.out.println("File not found: " + fileName);		
		}	
	}
	
	/*
	 * This method returns a List of all Book objects that have been loaded into the program
	 * @param N/A
	 * @return A List of all Book objects in the order they were loaded
	 */
	public List<Book> getAllBooks() {
		return new ArrayList<>(books);
	}
	
	// Removes a book 
	public void removeBook(Book book) {
		books.remove(book);
	}
	
	/*
	 * This method takes the provided ID number and returns the book with that ID number
	 * @param An int ID number no larger than the number of books in the library
	 * @return the book with the corresponding ID number
	 */
	public Book getBookById(int id) {		
		// checks each book in the order of its ID until it finds the book its looking for
		for (int i = 0; i < books.size(); i++) {	
			
			// directly compares book ID's to find a match
			if (books.get(i).getID() == id) {
				
				// once it finds a match, stops searching and returns the book
				return books.get(i);
				}		
		}
		
		// doesn't return anything if a book with that ID isn't found
		return null;
	}
	
	/*
	 * This method returns a List of Strings containing all unique keywords
	 * @param N/A
	 * @return A List of Strings containing all unique keywords
	 */
	public List<String> getAllKeywords() {
		// creates the ArrayList that will be returned
		ArrayList<String> keywords = new ArrayList<>();
		
		// checks each book for any keywords
		for (int i = 0; i < books.size(); i++) {
			
			// stores all found keywords in a new ArrayList
			ArrayList<String> bookKeywords = books.get(i).getKeywords();
			// this loop is used to filter out non-unique keywords
			for (int j = 0; j < bookKeywords.size(); j++) {
				
				// checks if the keywords already exists in the ArrayList, skips the word if it does
				if (!keywords.contains(bookKeywords.get(j))) {
					
					// adds only the accepted words
					keywords.add(bookKeywords.get(j));					
				}				
			}			
		}
		// returns a List of unique keywords
		return keywords;
	}
	
	/*
	 * This method returns a List of Book objects with the author being the one that was searched for
	 * Note: The spelling matters, but the capitalization does not 
	 * @param A String containing the searched for authors name
	 * @return A List of Book objects with the searched for author
	 */
	public List<Book> getAllBooksByAuthor(String author) {
		
		// creates the ArrayList that will be returned
		ArrayList<Book> authorBooks = new ArrayList<>();
		// checks each book in order to ensure it get all books by an author
		for (int i = 0; i < books.size(); i++) {
			
			// checks if the books author is the searched author, regardless of capitalization
			if (books.get(i).getAuthor().equalsIgnoreCase(author)) {
				
				// adds book only if it has the appropriate author
				authorBooks.add(books.get(i));
			}
		}
		// returns the List full of books by a certain author
		return authorBooks;
	}
	
	/*
	 * Returns a List of Book objects all with a particular keyword
	 * @param A String of the keyword being used as the search term
	 * @return A list of Book objects all with a certain keyword
	 */
	public List<Book> getAllBooksWithKeyword(String keyword) {
		
		// creates the ArrayList that will be returned
		ArrayList<Book> keywordBooks = new ArrayList<>();
		// checks each book in order to ensure it get all books with the provided keyword
		for (int i = 0; i < books.size(); i++) {
			
			// stores the keywords for a certain book
			ArrayList<String> bookKeywords = books.get(i).getKeywords();
			// goes through each keyword for each book
			for (int j = 0; j < bookKeywords.size(); j++) {
				
				// checks each keyword against the search word
				if (bookKeywords.get(j).equalsIgnoreCase(keyword)) {
					
					// if true, it adds the book to the return list, then it leaves the inner loop
					keywordBooks.add(books.get(i));
					break;
				}				
			}			
		}
		// returns the List full of books containing a certain keyword
		return keywordBooks;
	}
	
	/*
	 * This method returns a List of Book objects in which the title contains the search word 
	 * @param A String with a word contained within the title you are searching for 
	 * @return A List of Book objects all with a title that has the search word within it
	 */
	public List<Book> getAllBooksWithTitleLike(String searchWord) {
		
		ArrayList<Book> titleBooks = new ArrayList<>();
		
		// checks each book in order to ensure it get all books with the provided keyword
		for (int i = 0; i < books.size(); i++) {
			
			// gets the title of each book, ensures its all lowercase, then checks it to see if the all lowercase search word is in the title
			if (books.get(i).getTitle().toLowerCase().contains(searchWord.toLowerCase())) {				
				
				// adds each book with a title containing the search word
				titleBooks.add(books.get(i));				
			}		
		}
		// returns a List full of books with a title containing the search word
		return titleBooks;
	}	
	
	

	
	
	
	
}

