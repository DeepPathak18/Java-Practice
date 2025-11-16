public class Student {
    int id;
    String name;
    int marks1,marks2,marks3;
    Student(int id,String name,int marks1,int marks2,int marks3)
    {
        this.id=id;
        this.name=name;
        this.marks1=marks1;
        this.marks2=marks2;
        this.marks3=marks3;
    }
    void displayInfo()
    {
      
        System.out.println("Marks of Sub-1 : "+marks1);
        System.out.println("Marks of Sub-2 : "+marks2);
        System.out.println("Marks of Sub-3 : "+marks3);
    }
    void displayResult()
    {
        if(marks1<35 || marks2 <35 || marks3<35)
        {
            System.out.println("Fail");
        }
        else{
            System.out.println("Pass");
        }
    }
   @Override
   public String toString() {
       
       return "ID: "+id+"Name : "+name;
   }   
}
