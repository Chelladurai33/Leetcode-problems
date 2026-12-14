class Solution {
    public boolean checkPowersOfThree(int n) {
        int num=n;
        int rev=0;
        while(num > 1)
        {
            int rem=num%3;
            if(rem == 2)
            {
                return false;
            }
            num /= 3;
        }
        return true;
    }
}