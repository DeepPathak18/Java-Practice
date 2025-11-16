import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Regex{
    public static void main(String[] args) {
        String Mobilnumber = "7984198238";
        String name = "abababcd";

        String nameRegex = "^[A-Za-z]*$";
        String mobileregex = "^[6-9]\\d{9}$";

        Pattern mobilepattern = Pattern.compile(mobileregex);
        Pattern namePattern = Pattern.compile(nameRegex);

        Matcher nameMatcher = namePattern.matcher(name);
        Matcher mobilematcher = mobilepattern.matcher(Mobilnumber); 

        if (nameMatcher.matches()) 
        {
            System.out.println("Valid Name");
        }
        else 
        {
            System.out.println("Invalid Name");
        }
        if (mobilematcher.matches()) 
        {
            System.out.println("Valid Mobile Number");
        }
        else 
        {
            System.out.println("Invalid Mobile Number");
        } 
        
        // String str="abacabacabacaba";
        // String regex="(ab)+";
        // Pattern pat=Pattern.compile(regex);
        // Matcher mat=pat.matcher(str);
        // int count=0;
        // while(mat.find())
        // {
        //     count++;
        // }
        // System.out.println("Total Matches: " + count);
        // System.out.println(str.replaceAll("ab", "**"));
        
    }
}
