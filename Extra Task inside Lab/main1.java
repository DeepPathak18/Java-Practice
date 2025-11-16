import java.util.Scanner; 
class main1{
    public static void main(String []args)
    {
         Student s[]=new Student[3];
         for(int i=0;i<s.length;i++)
         {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter ID : ");
       int id=sc.nextInt();
       System.out.println("Enter Name : ");
       String name=sc.next();
       System.out.println("Enter Marks-1 : ");
       int marks1=sc.nextInt();
       System.out.println("Enter Marks-2 : ");
       int marks2=sc.nextInt();
       System.out.println("Enter Marks-3 : ");
       int marks3=sc.nextInt();
       Student s1=new Student(id,name,marks1,marks2,marks3);
       s[i]=s1;
    //    Student s2=new Student(id,name,marks1,marks2,marks3);
    //    Student s3=new Student(id,name,marks1,marks2,marks3);
         }
        //  s[0]=s1;
        //  s[1]=s2;
        //  s[2]=s3;
         for(int i=0;i<s.length;i++)
         {
         System.out.println(s[i]);
         s[i].displayInfo();
         s[i].displayResult();
         }
    //  sc.close;
    }
   
    
}