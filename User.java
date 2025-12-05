package coreJavaProject_EduSmart;

abstract class User {

	private String name;
	private String email;
	private int userId;
	
	User(String name, String email, int userId ){
       this.name= name;
      this.email= email ;
      this.userId = userId;
	}
	
	abstract void viewProfile();

	final void displayWelcome() {
		System.out.println("Welcome User");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	protected String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	protected int getUserId() {
		return userId;
	}

	public void setuserId(int userId) {
		this.userId = userId;
	}
}
