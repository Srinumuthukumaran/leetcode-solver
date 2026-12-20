class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length()-1;
        int j = num2.length()-1;

        int carry = 0;
        StringBuilder sb = new StringBuilder();

        while(i>=0 || j>=0 || carry>0){
            int sum = carry;
            if(i>=0){
                sum+=num1.charAt(i) - '0'; //Used to convert string to integer 
                i--;
            }
            if(j>=0){
                sum+=num2.charAt(j) - '0';  //ASCII value for '0' is 48
                j--;
            }
            sb.append(sum%10); //Used tto add last digitt to answer
            carry = sum/10;   //Used to remove last digit
        }
        return sb.reverse().toString();  //431 --> 134
    }
}