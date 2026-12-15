class Solution {
    public boolean isIsomorphic(String s, String t) {
        int freq1[]=new int[256];
        int freq2[]=new int[256];


        for(int i=0;i<s.length();i++)
        {
            char curr1=s.charAt(i);
            char curr2=t.charAt(i);

            int i1=curr1;
            int i2=curr2;

            if(freq1[curr1]!=freq2[curr2])
            {
                return false;
            }

            freq1[curr1]=i+1;
            freq2[curr2]=i+1;
        }
        return true;
    }
}