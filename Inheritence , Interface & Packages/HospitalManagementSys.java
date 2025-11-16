import java.util.Scanner;
class Staff
{
    private String name;
    private String Staffrole;
   
    public Staff(String name, String Staffrole)
    {
        // this.name = name;
        this.Staffrole = Staffrole;
    }
    public void work()
    {
        System.out.println(name+" is work as " + Staffrole+ " in Hospital");
    }

}
class Docters extends Staff
{
    private String name;
    private String specialization;
    private String mobilenumber;
   
    public Docters(String name, String specialization, String mobilenumber)
    {
        super(name, "Doctor");
        // this.name = name;
        this.specialization = specialization;
        this.mobilenumber = mobilenumber;
    }
    @Override
    public void work() 
    {
        super.work();
      
    }
    public void displayInfoofDocters() 
    {
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Mobile Number: " + mobilenumber);
    }
};
class Nurses extends Staff
{
    private String name;
    private String department;
    private String mobilenumber;

    public Nurses(String name, String department, String mobilenumber) 
    {
        super(name, "Nurse");
        // this.name = name;
        this.department = department;
        this.mobilenumber = mobilenumber;
    }   
    @Override
    public void work() 
    { 
        super.work();
      
    }
    public void displayInfoofNurses() 
    {
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Mobile Number: " + mobilenumber);
    }   
};
class AdministrativeStaff extends Staff
{
    private String name;
    private String role;
    private String mobilenumber;
    public AdministrativeStaff(String name, String role, String mobilenumber)
    {
        super(name, "Administrative Staff");
        this.name = name;
        this.role = role;
        this.mobilenumber = mobilenumber;
    }
    @Override
    public void work() 
    {
        super.work();
    
    }
    public void displayInfoofAdministrativeStaff()
    {
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Mobile Number: " + mobilenumber);
    }
};
public class HospitalManagementSys {
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of staff members: ");
        int n = sc.nextInt();
        Staff[] staffMembers = new Staff[n];
        for (int i = 0; i < n; i++) 
        {
            System.out.println("Enter Staff Type (Doctor/Nurse/Admin): ");
            String type = sc.next();

            System.out.println("Enter Name: ");
            String name = sc.next();

            System.out.println("Enter Mobile Number: ");
            String mobilenumber = sc.next();

            if (type.equalsIgnoreCase("Doctor")) 
            {
                System.out.println("Enter Specialization: ");
                String specialization = sc.next();
                staffMembers[i] = new Docters(name, specialization, mobilenumber);
            }   
            else if (type.equalsIgnoreCase("Nurse")) 
            {
                System.out.println("Enter Department: ");
                String department = sc.next();
                staffMembers[i] = new Nurses(name, department, mobilenumber);
            }
            else if (type.equalsIgnoreCase("Admin")) 
            {
                System.out.println("Enter Role: ");
                String role = sc.next();
                staffMembers[i] = new AdministrativeStaff(name, role, mobilenumber);
            }
            else 
            {
                System.out.println("Invalid Staff Type. Please enter Doctor, Nurse, or Admin.");
                i--;
            }
        }
        for(int i = 0; i < n; i++)
        {
            staffMembers[i].work();
        }

       
        sc.close();
}
}
