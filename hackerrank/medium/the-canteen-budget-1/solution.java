import java.util.*;
public class Canteen
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int t= sc.nextInt();
        int n= sc.nextInt();
        int p = sc.nextInt();
        int b = sc.nextInt();
        if(n*p<=b)
        System.out.print("YES");
        else
        System.out.print("NO");
    }
}
