class Solution {
    public int smallestNumber(int n, int t) {
        for(int res=n;res<n+t;res++){
            int product = 1;
            int current = res;

            while(current!=0){
                product = product*(current%10);
                current/=10;
            }
            if(product % t == 0 ){
                return res;
            }
        }
        return n;
    }
}