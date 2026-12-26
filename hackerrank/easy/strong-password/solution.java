import java.util.*;
public class Password 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int d = 0, up = 0, lc = 0, sp = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (Character.isUpperCase(ch))
                up++;

            if (Character.isLowerCase(ch))
                lc++;

            if (Character.isDigit(ch))
                d++;

            if (!Character.isLetterOrDigit(ch))
                sp++;
        }

        int missing = 0;

        if (up == 0) 
        missing++;
        if (lc == 0)
         missing++;
        if (d == 0) 
        missing++;
        if (sp == 0) 
        missing++;

        System.out.println(Math.max(missing, 6 - n));
        
}
}
