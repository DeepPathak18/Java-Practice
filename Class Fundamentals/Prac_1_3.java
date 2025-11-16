import java.util.Scanner;
class ChatSanitizer
{
     String[] badWords={"damn","hell","noob","shit","idiot","fool"};
     
     public String RemoveExtraSpaces(String str) 
     {
        str = str.trim();
        String clearstring = "";
        boolean lastSpace = false;
        for (int i = 0; i < str.length(); i++) 
        {
            char ch = str.charAt(i);
            if (ch == ' ') 
            {
                if (!lastSpace) 
                {
                    clearstring += ch;
                    lastSpace = true;
                }
            } 
            else 
            {
                clearstring += ch;
                lastSpace = false;
            }
        }
        return clearstring;
    }
      
    public String CapitalizationOfString(String str) 
    {    
        char[] charArr = str.toCharArray();
        if (charArr[0] >= 'a' && charArr[0] <= 'z') 
        {
            charArr[0] = (char)(charArr[0] - 32); 
        }
        for (int i = 1; i < charArr.length; i++) 
        {
            if (charArr[i] >= 'A' && charArr[i] <= 'Z') 
            {
                charArr[i] = (char)(charArr[i] + 32); 
            }  
        }
        return new String(charArr);
    }

    public String replaceBadWords(String str) 
    {
        String[] words = str.split(" ");
        for (int i = 0; i < words.length; i++) 
        {
            for (int j = 0; j < badWords.length; j++) 
            {
                if (words[i].equalsIgnoreCase(badWords[j])) 
                { 
                    String stars = "";
                    for (int k = 0; k < badWords[j].length(); k++) 
                    {
                        stars += "*";
                    }
                    words[i] = stars;
                }
            }
        }

        String result = "";
        for (int i = 0; i < words.length; i++) 
        {
            result += words[i];
            if (i < words.length - 1)
            {
                result += " ";
            }
        }
        return result;
    }
}

public class Prac_1_3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your String:");
        String str = sc.nextLine();

        ChatSanitizer cs = new ChatSanitizer();
        String clearString = cs.RemoveExtraSpaces(str);
        clearString = cs.replaceBadWords(clearString);
        clearString = cs.CapitalizationOfString(clearString);

        System.out.println("Sanitized String : " + clearString);
        sc.close();
    }
}
