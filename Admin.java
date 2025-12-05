package coreJavaProject_EduSmart;

public class Admin extends User {

	Admin(String name, String email, int userId) {
		super(name, email, userId);
		// TODO Auto-generated constructor stub
	}
	
	public void removeUser(User user) {
		System.out.println(" Removing user : "+user.getName());
	}

	@Override
	void viewProfile() {
		// TODO Auto-generated method stub
		System.out.println("****Admin Profile****");
		System.out.println("Admin name:"+getName());
	}

}
