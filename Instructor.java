package coreJavaProject_EduSmart;

public class Instructor extends User {

	
	String createdCourse1;
	String createdCourse2 ;
	
	Instructor(String name, String email, int userId, String createdCourse1, String createdCourse2) {
		super(name, email, userId);
		 this.createdCourse1= createdCourse1 ;
		this.createdCourse2= createdCourse2 ;
		
	}

	@Override
	void viewProfile() {
		// TODO Auto-generated method stub
		System.out.println("****Instructor Profile****");
		System.out.println("Instructor name: " +getName());
		System.out.println("Course created : "+createdCourse1 +" and "+createdCourse2);
		
	}

	public void createCourse(String courseName) {
		 if (createdCourse1 == null) createdCourse1 = courseName;
		    else if (createdCourse2 == null) createdCourse2 = courseName;
		    else System.out.println("Cannot create more than 2 courses");
		
	}
}
