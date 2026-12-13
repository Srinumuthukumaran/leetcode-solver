class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int bottles = numBottles;//13-->14
        int empty = numBottles;//13-->8
        while(empty >= numExchange){//13>6-->8>7
            empty = empty - numExchange + 1;//13-6+1=8-->8-7+1=0
            bottles++;//14-->15
            numExchange++;//7-->8
        }
        return bottles;//15
    }
}
/*Bottles =13 exc=6 
   1)13 are drunk & 13 are empty
   2)You can exchange 6 empty bottles for 1 bottle --> 13-6 = 7
   3)Recive full bottle and druk it.becomes another empty bottle
   4)Total empty bottle =8 & total bottles drunk is *[14]*
   5)Increase exchange +1(numExchange=6 to 7)
   6)8 are empty exchange 7 bottles for 1 --> 8-7=1
   7)Recieve full bottle and drunk it.becomes another empty bottle
   8)Total empty bottle =2 & total bottles drunk is *[15]
   9)Increase exchange by +1(numExchange=7 to 8)
   10)2 empty exchange of 8 for 1 can't possible 
   11) Stop it
*/