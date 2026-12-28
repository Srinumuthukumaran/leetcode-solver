class Solution {
    public int reverseDegree(String s) {
        int sum = 0;

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            int rev = 26 - (ch - 'a');
            //26-(26-26) = 26 --> 26-(25-26) = 25 --> 26-(24-26)=24
            int pos = i+1;
            //1-->2-->3 
            sum += rev*pos;
            //26*1 = 26 --> 25*2 = 50 --> 24*3 = 72 [26+50+72] = 148
        }
        return sum;

    }
}