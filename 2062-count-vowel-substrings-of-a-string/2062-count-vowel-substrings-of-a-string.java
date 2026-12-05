class Solution {
    public int countVowelSubstrings(String word) {
        int count=0;
        for(int i=0;i<word.length();i++)
        {
            for(int j=i;j<word.length();j++)
            {
                String ans=word.substring(i,j+1);
                if(ans.length()>=5)
                {
                    boolean b=check(ans);
                    if(b)
                    {
                        System.out.println(ans);
                        count++;
                    }
                }
            }
        }
        return count;
    }
    public static boolean check(String s)
    {
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            char c =s.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            {
                count++;
            }
        }
        if(s.length()==count && s.contains("a") && s.contains("e") && s.contains("i")
                    && s.contains("o")    && s.contains("u"))
        {
            return true;
        }
        return  false;
    }
}