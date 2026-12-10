public class Book
{
	private static int nextBookCode = 0;

	private int bookCode;
	private String title;
	private String author;
	private boolean isBorrowed;

	public Book(String title, String author)
	{
		this.bookCode = nextBookCode++;
		this.title = title;
		this.author = author;
		this.isBorrowed = false;
	}

	public static int getNextBookCode() {
		return nextBookCode;
	}

	public static void setNextBookCode(int nextBookCode) {
		Book.nextBookCode = nextBookCode;
	}

	public int getBookCode() {
		return bookCode;
	}

	public void setBookCode(int bookCode) {
		this.bookCode = bookCode;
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

	public boolean isBorrowed() {
		return isBorrowed;
	}

	public void setBorrowed(boolean borrowed) {
		isBorrowed = borrowed;
	}

	@Override
	public String toString() {
		return " Code: " + getBookCode() + " - " + getTitle() + " - " + getAuthor() + " - " + (isBorrowed() ? "Not Available" : "Available");
	}
}
