class Solution {
    public int mean(int[] arr) {
        // code here
        int s=0;
        for(int i=0; i< arr.length;i++)
        {
            s=s+arr[i];
        }
        return (s/arr.length);
    }

    public int median(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 != 0) 
        return arr[n / 2];               
         else 
         return (arr[n / 2 - 1] + arr[n / 2]) / 2;
}
}
