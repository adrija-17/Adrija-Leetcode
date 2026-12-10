import java.util.*;
public class Weather
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner (System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
        int n= sc.nextInt();
        int arr[]=new int[n];
        int rise=0,fall=0,i;
         for(i=0;i<n; i++ )
            {
              arr[i]=sc.nextInt();
            }  
            for(i=0;i<n-1; i++ )
            {
            if(arr[i]<arr[i+1])
            rise++;
            else if(arr[i]==arr[i+1])
            continue;
            else
            fall++;
        }
        if(rise>fall)
        System.out.println("WARMER");
        else if(fall>rise)
        System.out.println("COOLER");
        else
        System.out.println("SAME");
        }
    }
}
