class GFG {
    public static void main(String[] args) {
        String st="";
        String s="Geeks for Geeks ";
        for(int i=0; i<s.length();i++)
        {
            char c= s.charAt(i);
            if(c==' ')
            {
            System.out.println(st);
            st="";
            }
            else
            st+=c;
        }
    }
}