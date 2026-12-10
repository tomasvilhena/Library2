import java.util.ArrayList;

public class Library
{
	private ArrayList<Book> books;
	private ArrayList<User> users;
	private ArrayList<Borrowed> borrowedBooks;

	public Library() {
		this.books = new ArrayList<Book>();
		this.users = new ArrayList<User>();
		this.borrowedBooks = new ArrayList<Borrowed>();
	}

	public void listBooks()
	{
		System.out.println("=== Book List ===");

		for (Book book: books)
		{
			System.out.println(book.toString());
		}

		for (Borrowed book: borrowedBooks)
		{
			System.out.println(book.toString());
		}
	}

	public void listBorrowedBooks()
	{
		System.out.println("=== Borrowed Book List ===");

		for (Borrowed book: borrowedBooks)
		{
			System.out.println(book.toString());
		}
	}

	public void addBook(Book book)
	{
		books.add(book);
	}

	public void removeBook(int bookCode)
	{
		for (Book book: books)
		{
			if (book.getBookCode() == bookCode)
			{
				books.remove(book);
			}
		}

		for (Borrowed book: borrowedBooks)
		{
			if (book.getBook().getBookCode() == bookCode)
			{
				borrowedBooks.remove(book);
			}
		}
	}

	public void listUsers()
	{
		System.out.println("=== User List ===");
		for (User user: users)
		{
			System.out.println(user.toString());
		}
	}

	public void addUser(User user)
	{
		users.add(user);
	}

	public void borrowBook(int bookCode, int userCode)
	{
		for (Book book: books)
		{
			if (book.getBookCode() == bookCode)
			{
				this.books.remove(book);
				book.setBorrowed(true);

				for (User user: users)
				{
					if (user.getUserCode() == userCode)
					{
						this.borrowedBooks.add(new Borrowed(book, user));
						break;
					}
				}

				break;
			}
		}


	}

	public void returnBook(int bookCode)
	{
		for (Borrowed borrowedBook: borrowedBooks)
		{
			if (borrowedBook.getBook().getBookCode() == bookCode)
			{
				borrowedBooks.remove(borrowedBook);
				borrowedBook.getBook().setBorrowed(false);
				this.books.add(borrowedBook.getBook());
				break;
			}
		}
	}

	public boolean hasUsers()
	{
		return !users.isEmpty();
	}

	public boolean hasBorrwoedBooks()
	{
		return !borrowedBooks.isEmpty();
	}

	public boolean hasBooks()
	{
		return !books.isEmpty();
	}

	public int highestUserCode()
	{
		int highestCode = 0;

		for (User user: users)
		{
			if (user.getUserCode() > highestCode)
			{
				highestCode = user.getUserCode();
			}
		}

		return highestCode;
	}

	public int highestBookCode()
	{
		int highestCode = 0;

		for (Book book: books)
		{
			if (book.getBookCode() > highestCode)
			{
				highestCode = book.getBookCode();
			}
		}

		return highestCode;
	}

	public int highestBorrowedBookCode()
	{
		int highestCode = 0;

		for (Borrowed book: borrowedBooks)
		{
			if (book.getBook().getBookCode() > highestCode)
			{
				highestCode = book.getBook().getBookCode();
			}
		}

		return highestCode;
	}

	public boolean userExists(int code)
	{
		for (User user: users)
		{
			if (user.getUserCode() == code)
			{
				return true;
			}
		}

		return false;
	}

	public boolean bookExists(int code)
	{
		for (Book book: books)
		{
			if (book.getBookCode() == code)
			{
				return true;
			}
		}

		return false;
	}

	public boolean borrowedBookExists(int code)
	{
		for (Borrowed book: borrowedBooks)
		{
			if (book.getBook().getBookCode() == code)
			{
				return true;
			}
		}

		return false;
	}

	public void findBook(String title)
	{
		for (Book book: books)
		{
			if (book.getTitle().toLowerCase().equals(title))
			{
				System.out.println(book.toString());
			}
		}

		System.out.println("The book was not found, it might have been borrowed, or it does not exist in the library");
	}

}
