class Solution {
    public int countSpecialIntegers(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int count=0;
            int a=-1,b=-1,c=-1;
            for(int j=0;j<n;j++)
            {
                if(nums[j]==nums[i])
                {
                    count++;
                    if(a==-1)
                    {
                        a=j;
                    }
                    else if(b==-1)
                    {
                        b=j;
                    }
                    else if(c==-1)
                    {
                        c=j;
                    }
                }
            }
            if(count==3)
            {
                System.out.println(nums[a]);
                if(b-a==c-b)
                {
                   set.add(nums[i]);
                }
            }
        }
        return set.size();
    }
}