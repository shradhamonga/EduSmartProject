package coreJavaProject_EduSmart;

public class Course {
	String title;
	int durationInHours;
	final int MAX_STUDENTS =5;
	
	
	Course(String title){
		 this.title= title;
	}
	
	Course(String title, int durationInHours, int MAX_STUDENTS ){
		this.title = title ;
		this.durationInHours= durationInHours ;
		
		
	}
	void showCourseDetails() {
		System.out.println("Course details are "+title+"\n Duration in hours"+durationInHours+"\n Max students allowed"+MAX_STUDENTS);
	}
}
