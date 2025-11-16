import java.util.Scanner;
class Employee 
{
    private int id;
    private String name;
    private String dept;
    private int salary;
    private String status;

    Employee(int id, String name, String dept, int salary, String status) 
    {
        this.id=id;
        this.name=name;
        this.dept=dept;
        this.salary=salary;
        this.status = status;
    }
    String getStatus() 
    {
        return status;
    }
    void display() 
    {
        System.out.println("ID : " +id);
        System.out.println("Name : " +name);
        System.out.println("Department: " +dept);
        System.out.println("Salary : " +salary);
        System.out.println("Status : " +status);
    }
}
public class Prac_1_1 {
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number which entry you will to have enter : ");
        int n=sc.nextInt();
        Employee[] e=new Employee[n];
        int countP=0;
        int countC=0;
        int totalobj=0;
        for (int i=0;i<e.length;i++) 
        {
            
            System.out.print("Enter ID: ");
            int id=sc.nextInt();
            System.out.print("Enter Name: ");
            String name=sc.next();
            System.out.print("Enter Department: ");
            String dept=sc.next();
            System.out.print("Enter Salary: ");
            int salary=sc.nextInt();
            System.out.print("Enter Status (Permanent/Contract): ");
            String status=sc.next();

            e[i]=new Employee(id,name,dept,salary,status);

            if(status.equalsIgnoreCase("Permanent")) 
            {
                countP++;
            } 
            else if(status.equalsIgnoreCase("Contract")) 
            {
                countC++;
            }
        }
        for(Employee emp:e) 
        {
            System.out.println("--------------------------------------");
            emp.display(); 
            totalobj++;   
        }
        System.out.println("--------------------------------------");
        System.out.println("Number of Permanent Employees: " + countP);
        System.out.println("Number of Contract Employees : " + countC);
        System.out.println("Number of Total Employees : " + totalobj);
        System.out.println("Deep Pathak - 24CE095");

        sc.close();
    }
}
