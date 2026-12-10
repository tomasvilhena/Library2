public class Borrowed
{
	private Book book;
	private User user;

	public Borrowed(Book book, User user)
	{
		this.book = book;
		this.user = user;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString()
	{
		return book.toString() + "\n\tCurrently borrowed by: " + user.toString();
	}
}
