class Solution {
    public int binarySearch(int[] arr, int k) {
        // code here
        int lb=0, ub=arr.length-1;
                while(lb<=ub)
                {
                    int p= lb+ (ub-lb)/2;
                    if(arr[p]==k)
                    return p;
                    else if (arr[p]<k)
                    lb=p+1;
                    else
                    ub=p-1;
                }
                return -1;
    }
}