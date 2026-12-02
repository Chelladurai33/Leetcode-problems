class Solution {
    public List<List<Integer>> findMatrix(int[] num) {
        List<Integer> nums = new ArrayList<>();
        for(int n : num)
        {
            nums.add(n);
        }
        List<List<Integer>> ans = new ArrayList<>();
        fun(nums,ans,new ArrayList<>());
        return ans;
    }
    static void fun(List<Integer> list,List<List<Integer>> ans,List<Integer> dummy)
    {
        if(list.size()==0)
        {
            return;
        }
        for(int i=0;i<list.size();i++)
        {
            int val = list.get(i);
            if(!dummy.contains(val))
            {
                dummy.add(val);
                list.remove(i);
                i--;
            }
        }
        ans.add(dummy);
        fun(list,ans,new ArrayList<>());
    }
}