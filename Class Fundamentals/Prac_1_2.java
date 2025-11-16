import java.util.Scanner;
class Student 
{
    String name;
    int id;
    // Course c; 
    Student(String name, int id)
    {
        this.name = name;
        this.id = id;
    }

    public void displaySTDdetails() 
    {
        System.out.println("Name : " + name);
        System.out.println("ID : " + id);
    }

    // 1st Inner Class
    class Course 
    {
        String CourseName;
        int CourseCode;

        Course(String CourseName, int CourseCode) {
            this.CourseName = CourseName;
            this.CourseCode = CourseCode;
        }

        public void displayCoursedetails() {
            System.out.println("Course Name : " + CourseName);
            System.out.println("Course Code : " + CourseCode);
        }
    }

    // 2nd Inner Class 
    void checkEnrollment(int enrollmentId, int semester, String grade) 
    {
        class Enrollment 
        {
            int EnrollmentId;
            int Semester;
            String Grade;

            Enrollment(int EnrollmentId, int Semester, String Grade)
            {
                this.EnrollmentId = EnrollmentId;
                this.Semester = Semester;
                this.Grade = Grade;
            }

            void displayEnrollmentdetails() 
            {
                System.out.println("Enrollment ID : " + EnrollmentId);
                System.out.println("Enrollment Semester : " + Semester);
                System.out.println("Enrollment Grade : " + Grade);
            }
        }

        Enrollment e = new Enrollment(enrollmentId, semester, grade);
        e.displayEnrollmentdetails();
    }

    // 3rd - Anonymous Class Example
    void displaySSdetails() 
    {
        new Object() {
            void check(int marks) 
            {
                if (marks > 35) 
                {
                    System.out.println("Pass: You are eligible for Scholarship");
                }
                 else 
                 {
                    System.out.println("Fail: You are not eligible for Scholarship");
                }
            }
        }.check(id);
    }
}

public class Prac_1_2 
{
    public static void main(String[] args) 
    {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many students details you want to enter: ");  
        int n=sc.nextInt();
        Student[] std = new Student[n];
        for (int i = 0; i < std.length; i++) 
      {
            System.out.print("Enter Name: ");
            String name = sc.next();
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            Student s = new Student(name, id);

            System.out.print("Enter Course Name: ");
            String courseName = sc.next();
            System.out.print("Enter Course Code: ");
            int courseCode = sc.nextInt();
            // s.c = s.new Course(courseName, courseCode);

            
            System.out.print("Enter Enrollment ID: ");
            int enrollmentId = sc.nextInt();
            System.out.print("Enter Semester: ");
            int semester = sc.nextInt();
            System.out.print("Enter Grade: ");
            String grade = sc.next();

            std[i] = s;

            
            System.out.println("------------------------------------------------------");
            s.displaySTDdetails();
            // s.c.displayCoursedetails();
            // s.checkEnrollment(enrollmentId, semester, grade);
            s.displaySSdetails();
            System.out.println("------------------------------------------------------");
        }

        sc.close();
    }
}

       
        // s.displaySTDdetails();

     
        // Student.Course c = s.new Course("Java Programming", 1001);
        // c.displayCoursedetails();

        
        // s.checkEnrollment();

       
        // s.displaySSdetails();
    

