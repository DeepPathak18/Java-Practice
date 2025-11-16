import java.util.Scanner;
class ExceptionINCalculator
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n1=0, n2=0,opt=0,result;
    try
    {
        try 
        {
            System.out.print("Enter first number: ");
            n1 = Integer.parseInt(sc.next());
            System.out.print("Enter second number: ");
            n2 = Integer.parseInt(sc.next());
            System.out.println("Select operation :");
            opt=sc.next().charAt(0);
        }
        catch (NumberFormatException e) 
        {
            System.out.println("Invalid number format. Please enter a valid integer.");
        }
        switch(opt)
        {
            case '+': 
                result = n1 + n2;
                System.out.println("Addition of Two Number: " + result);
                break;
            case '-':   
                result = n1 - n2;
                System.out.println("Subtraction of Two Number: " + result);
                break;
            case '*': 
                result = n1 * n2;
                System.out.println("Multiplication of Two Number: " + result);  
                break;
            case  '/': 
                try 
                {
                    result = n1 / n2;
                    System.out.println("Division of Two Number: " + result);
                } 
                catch (ArithmeticException e) 
                {
                    System.out.println("Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid option selected.");
        }
    }
        catch(Exception e)
        {
            System.out.println("Some Exception Occurred");
        }
        finally   
        {
            System.out.println("calculation finished"); 
            System.out.println("24CE095- Deep Pathak");
        }  
         sc.close(); 
}
}