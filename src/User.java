public class User
{
	private static int nextUserCode = 0;
	private int userCode;
	private String username;

	public User(String username)
	{
		this.userCode = nextUserCode++;
		this.username = username;
	}

	public static int getNextUserCode() {
		return nextUserCode;
	}

	public static void setNextUserCode(int nextUserCode) {
		User.nextUserCode = nextUserCode;
	}

	public int getUserCode() {
		return userCode;
	}

	public void setUserCode(int userCode) {
		this.userCode = userCode;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@Override
	public String toString() {
		return getUsername() + " - " + getUserCode();
	}
}
