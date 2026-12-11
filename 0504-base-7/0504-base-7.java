class Solution {
    public String convertToBase7(int num) {
        //return Integer.toString(num,7);
        if(num == 0){
            return "0";
        }
        boolean neg = num<0;
        num = Math.abs(num);
        StringBuilder sb = new StringBuilder();
        while(num>0){
            int rem = num%7;
            sb.append(rem);
            num/=7;
        }
        if(neg){
            sb.append("-");
        }
        return sb.reverse().toString();
    }
}