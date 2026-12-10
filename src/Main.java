public class Main
{
	public static InputReader inputReader = new InputReader();
	public static Library library = new Library();

	public static void main(String[] args)
	{
		menu();
	}

	public static void menu()
	{
		System.out.println("=== Library Menu ===");
		System.out.println("1. Register a book");
		System.out.println("2. Register a user");
		System.out.println("3. List books");
		System.out.println("4. List users");
		System.out.println("5. Borrow Book");
		System.out.println("6. Show all borrowed Books");
		System.out.println("7. Return a Book");
		System.out.println("8. Search Book by title");
		System.out.println("9. Remove Book");
		System.out.println("10. Leave");
		int option = inputReader.getIntegerNumber("Select an option", 1, 10);

		switch (option)
		{
			case 1: {
				String title = inputReader.getText("Insert the Title of the book");
				String author = inputReader.getText("Insert the Author of the book");
				Book book = new Book(title, author);
				book.toString();
				library.addBook(book);
				break;
			}
			case 2:
				String username = inputReader.getText("Insert the username of the new user");
				User user = new User(username);
				user.toString();
				library.addUser(user);
				break;
			case 3:
				library.listBooks();
				break;
			case 4:
				library.listUsers();
				break;
			case 5: {
				if (!library.hasBooks()) {
					System.out.println("Cant Borrow because the library is empty or has no borrowable books");
					menu();
				}

				if (!library.hasUsers()) {
					System.out.println("Cant Borrow because there are no users to borrow the book");
					menu();
				}

				library.listUsers();
				int userCode = inputReader.getIntegerNumber("Insert the user's code", 0, library.highestUserCode());

				if (!library.userExists(userCode)) {
					System.out.println("No user found with this id number");
					menu();
				}

				library.listBooks();
				int bookCode = inputReader.getIntegerNumber("Insert the Book code to borrow", 0, library.highestBookCode());

				if (!library.bookExists(bookCode)) {
					System.out.println("No book found with this id number");
					menu();
				}

				library.borrowBook(bookCode, userCode);
				break;
			}
			case 6:
				library.listBorrowedBooks();
				break;
			case 7: {
				if (!library.hasBorrwoedBooks())
				{
					System.out.println("There are no books to return");
					menu();
				}

				library.listBorrowedBooks();

				int bookCode = inputReader.getIntegerNumber("Insert the Book code to borrow", 0, library.highestBorrowedBookCode());

				if (!library.borrowedBookExists(bookCode)) {
					System.out.println("No Borrowed book found with this id number");
					menu();
				}

				library.returnBook(bookCode);

				break;
			}
			case 8:
			{
				String title = inputReader.getText("Insert the title of the book to search for");
				library.findBook(title.toLowerCase());
				break;
			}
			case 9:
			{
				if (!library.hasBooks()) {
					System.out.println("Cant Remove because the library is empty or has no removable books");
					menu();
				}

				library.listBooks();
				int bookCode = inputReader.getIntegerNumber("Insert the Book code to remove", 0, library.highestBorrowedBookCode());

				if (!library.bookExists(bookCode)) {
					System.out.println("No book found with this id number");
					menu();
				}

				library.removeBook(bookCode);
				break;
			}
			case 10:
				System.exit(0);
		}

		menu();
	}
}
