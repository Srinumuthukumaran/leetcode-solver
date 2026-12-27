class Solution {
    public int distributeCandies(int[] candyType) {
        int total = candyType.length;
        Set<Integer> set = new HashSet<>();

        for(int i=0;i<total;i++){
            set.add(candyType[i]);
        }

        if(set.size() > total / 2){
            return total / 2;
        }
        else{
            return set.size();
        }
    }
}