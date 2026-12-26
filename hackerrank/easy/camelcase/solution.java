import java.util.*;
public class CamelCase
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        String s=sc.next();
        int c=0;
        for(int i=0; i<s.length(); i++)
        {
            char ch =s.charAt(i);
            if(i==0)
            {
                if(Character.isLowerCase(ch))
                c++;
            }
            else if(Character.isUpperCase(ch))
            c++;
            else
            continue;
        }
        System.out.print(c);
    }
}
