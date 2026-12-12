class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int drinkedBottles = 0;
        int emptyBottles = 0;

        while(numBottles > 0){
            drinkedBottles+=numBottles;//15-->+3-->18-->+1-->19
            emptyBottles+=numBottles;//15-->3-->3

            numBottles = emptyBottles / numExchange; //3-->1
            emptyBottles = emptyBottles % numExchange; //3-->3
        }
        return drinkedBottles;
    }
}