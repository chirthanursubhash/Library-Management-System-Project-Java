package Projects.lib;
import java.util.*;

// base class for book
class Book{
	protected String title;
	protected String author;
	protected int copiesAvailable;
	
	public Book(String title,String author,int copiesAvilable) {
		this.title=title;
		this.author=author;
		this.copiesAvailable=copiesAvilable;
	}
	public void DisplayDetails() {
		System.out.println("Title : " +title+" Author : "+author+" Copies : "+copiesAvailable);
		
	}
	public boolean barrowBook() {
		if(copiesAvailable >0) {
			copiesAvailable--;
			return true;
		}
		return false;
	}
	public void returnBook() {
		copiesAvailable++;
	}
	
}

//for geners or type of books
class FictionBooks extends Book{
private String genre;

	public FictionBooks(String title, String author, int copiesAvilable, String genre ) {
		super(title, author, copiesAvilable);
		this.genre=genre;
	}
	@Override
	public void DisplayDetails() {
		super.DisplayDetails();
		System.out.println("Genre : "+genre);
	}
	
	
}
class NonFictionBooks extends Book{
private String Subject;

	public NonFictionBooks(String title, String author, int copiesAvilable, String Subject ) {
		super(title, author, copiesAvilable);
		this.Subject=Subject;
	}
	@Override
	public void DisplayDetails() {
		super.DisplayDetails();
		System.out.println("SUBJECT : "+Subject);
	}
}

//user class
class User{
	private String name;
	private Book[] barrowedBooks;
	private int barrowCount;
	
	public User(String name) {
		this.name=name;
		barrowedBooks=new Book[10]; //max borrowed book count
		barrowCount=0;
	}
	public String getName() {
		return name;
		
	}
	
	// for borrowing book
	public void barrowBook(Book book) {
		if(barrowCount >= barrowedBooks.length) {
			System.out.println("Can't Borrow more Books");
			return;
		}
		if(book.barrowBook()) {
			barrowedBooks[barrowCount++]=book;
			System.out.println(name+" Borrowed "+book.title);
		}
		else {
			System.err.println("No Copies Available for borrowing");
		}
	}
	
	// for returning the books
	public void returnBook(String title) {
		for (int i=0; i< barrowCount; i++) {
			if(barrowedBooks[i] !=null && barrowedBooks[i].title.equalsIgnoreCase(title) ) {
				barrowedBooks[i].returnBook();
				System.out.println(name  +" returned "+title);
			//shift remaining books left
			for(int j=i; j<= barrowCount -1;j++) {
				barrowedBooks[j]=barrowedBooks[j+1];
			}
			barrowedBooks[--barrowCount] = null;
			return;
		}
	}
	System.err.println("Book not found in Borrowd list.");
}
}

// library class
class Library{
	private Book[] books;
	private int count;
	private User[] users;
	private int userCount;
	
	//constructor
	public Library(int size) {
		books=new Book[size];
		count=0;
		users=new User[20];//max users in lib
		userCount=0;		
	}
	
	//method for add book 
	public void addBook(Book book) {
		if(count < books.length ) {
			books[count++]=book;
			System.out.println("Book added Successfully .");
		}else {
			System.err.println("Library is full");
		}	
	}
	
	//display details of the book
	public void DisplayBooks() {
		if(count ==0) {
			System.err.println("No books are available.");
		}else {
			for(int i=0; i< count;i++) {
				books[i].DisplayDetails();
			}
		}
	}
	
	
	// search book by the title
	public Book searchBook(String title) {
		for (int i=0; i< count ; i++) {
			if(books[i].title.equalsIgnoreCase(title)) {
				return books[i];
			}
		}
		return null;
	}
	
	//this for users count
	public User getUser(String name) {
		for (int i=0; i< userCount ; i++) {
			if(users[i].getName().equalsIgnoreCase(name)) {
				return users[i];
			}
		}
		if(userCount < users.length) {
			users[userCount]=new User(name);
			return users[userCount++];
		}else {
			System.out.println("max user limit reached");
			return null;
		}
	}
	
}
	
//main class
public class LibProject {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		Library lib= new Library(20);
		
		while(true) {
			System.out.println("-----Library Management System-----");
			System.out.println("1. Add a Book.");
			System.out.println("2. Display All Books.");
			System.out.println("3. Search Book By Title.");
			System.out.println("4. Borrow Book.");
			System.out.println("5. Return Book.");
			System.out.println("6. Exit.");
			System.out.println("----------------------------------");
			System.out.print("Enter your choice : ");
			
			int choice=sc.nextInt();
			
			sc.nextLine();
			
			String title,author,userName;
			int copies,type;
			Book book;
			
			switch(choice) {
			case 1 :
				
				System.out.print("Enter book type ( 1. for fictional | 2. for Non fictional ) : ");
				type=sc.nextInt();
				sc.nextLine();
				System.out.print("Enter book title : ");
				title=sc.nextLine();
				System.out.print("Entern author Name : ");
				author=sc.nextLine();
				System.out.println("Enter Number of Copies : ");
				copies=sc.nextInt();
				sc.nextLine();
						
				if(type == 1) {
					System.out.println("Enter Genre : ");
					String genre=sc.nextLine();
					lib.addBook(new FictionBooks(title,author,copies,genre));	
				}else {
					System.out.println("Enter Subject : ");
					String Subject=sc.nextLine();
					lib.addBook(new NonFictionBooks(title,author,copies,Subject));
				}
				break;
			case 2:
				lib.DisplayBooks();
				break;
			case 3 :
				System.out.println("Enter book title to Search :");
				title=sc.nextLine();
				book=lib.searchBook(title);
				if(book != null) {
					book.DisplayDetails();
				}else {
					System.err.println("Books is not fount.");	
				}
				break;
			case 4:
				System.out.println("Eneter your Name : ");
				userName=sc.nextLine();
				System.out.println("Enter book title name to borrow : ");
				title=sc.nextLine();
				book=lib.searchBook(title);
				if(book != null) {
					User user=lib.getUser(userName);
					if(user != null) {
						user.barrowBook(book);
					}else {
						System.err.println("Book is not found.");		
					}
				}
				break;
			case 5:
				System.out.println("Enter your name : ");
				userName=sc.nextLine();
				System.out.println("Enter book title name to return : ");
				title=sc.nextLine();
				User user=lib.getUser(userName);
				if(user != null){
					user.returnBook(title);	
				}
				break;
			case 6:
				System.out.println(" Exiting...");
				System.exit(0);
				break;
			default:
				System.out.println("Invalid Number Entered");
				sc.close();
				
			}
		}
		
	}

}
