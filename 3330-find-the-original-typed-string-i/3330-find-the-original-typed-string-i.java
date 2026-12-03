class Solution {
    public int possibleStringCount(String word) {
        if(word.length()==1) return 1;
        int count=0;
        char arr[]=word.toCharArray();
        int c=0;
        int n=arr.length;
        System.out.print(Arrays.toString(arr));
        for(int i=0;i<n-1;i++)
        {
            if(arr[i]==arr[i+1])
            {
                c++;
            }
            else
            {
                count+=c;
                c=0;
            }
        }
        if(arr[n-1]==arr[n-2])
        {
            count+=c;
        }
        return count+1;
    }
}