package coreJavaProject_EduSmart;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Student s1 = new Student("Shradha Monga", "Shradha@email.com", 123, "Java", "Python");
Student s2 = new Student("Akhil Verma", "akhil@email.com", 316, "C#", "Android app development");

Course C1 = new Course("Selenium Automation");
Course c2 = new Course("Automation in selenium", 50, 10);

Admin A1 = new Admin("Priyanka", "priyanka@email.com", 777);
Admin A2 = new Admin("Shubhi", "shubhi@email.com", 100);

Instructor I1= new Instructor("Rahul shetty", "rahul@email.com", 567, "selenium automation with Java", "Playwright");
Instructor I2= new Instructor("Pankaj", "pankaj@email.com", 898, "step by step automation", "Coding made easy");

s1.displayWelcome();
s1.viewProfile();
s1.trackProgress();

s1.enrollCourse("Java");

s2.displayWelcome();
s2.viewProfile();
s2.trackProgress();

A1.displayWelcome();
A1.viewProfile();

A2.displayWelcome();
A2.viewProfile();
A2.removeUser(s2);

I1.displayWelcome();
I1.viewProfile();

I2.displayWelcome();
I2.viewProfile();

C1.showCourseDetails();
c2.showCourseDetails();

		
	}

}
