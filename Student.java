package coreJavaProject_EduSmart;

public class Student extends User implements ProgressTracker {

	String enrolledCourse1;
	String enrolledCourse2 ;
	
	Student(String name, String email, int userId, String enrolledCourse1, String enrolledCourse2 ) {
		super(name, email, userId);
		this.enrolledCourse1 = enrolledCourse1 ;
		this.enrolledCourse2= enrolledCourse2 ;
	}

	@Override
	void viewProfile() {
		// TODO Auto-generated method stub
		System.out.println("****Student Profile****");
		System.out.println("Student name: "+getName());
		System.out.println("Student Email:"+getEmail());
		System.out.println("Student ID:"+getUserId());
		System.out.println("Enrolled courses: "+enrolledCourse1+" and "+enrolledCourse2);
	}
	
	public void enrollCourse(String courseName) {
		
		if(enrolledCourse1 == null) {
		    enrolledCourse1 = courseName;
		} else if(enrolledCourse2 == null) {
		    enrolledCourse2 = courseName;
		} else {
		    System.out.println("Cannot enroll more than 2 courses.");
		}
		
		
	}
	 public void trackProgress() {
		 System.out.println("Tracking the progress of " +getName()+" enrolled in "+enrolledCourse1+" and "+enrolledCourse2);
		 
	 }

	
}
