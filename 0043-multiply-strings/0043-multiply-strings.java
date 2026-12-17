class Solution {
    public String multiply(String num1, String num2) {
        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n];
        for (int i = m - 1; i >= 0; i--) 
        {
            for (int j = n - 1; j >= 0; j--) 
            {
                int n1 = num1.charAt(i) - '0';
                int n2 = num2.charAt(j) - '0';
                int pro = (n1 * n2) + res[i + j + 1];
                res[i + j + 1] = pro % 10;
                res[i + j] += pro / 10;
            }
        }
        StringBuilder ans = new StringBuilder();
        for (int digit : res) 
        {
            if (ans.length() == 0 && digit == 0) 
            {
                continue;
            }
            ans.append(digit);
        }
        return ans.length() == 0 ? "0" : ans.toString();
    }
}