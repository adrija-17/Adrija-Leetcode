class Solution {
    public void reverseString(char[] s) {
        int front =0, back=s.length-1;
       while(front<back)
        {
            char temp=s[front];
            s[front]=s[back];
            s[back]=temp;
            back--;
            front++;
        }
        for(int i=0; i<s.length;i++)
        System.out.print(s[i]);
    }
}