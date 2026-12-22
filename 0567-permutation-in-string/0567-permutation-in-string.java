class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        int a = s1.length();
        int b = s2.length();
        if(a>b){
            return false;
        }
        for(int i=0;i<a;i++){
            char a1 = s1.charAt(i);
            map1.put(a1,map1.getOrDefault(a1,0)+1);
        }
        int i=0;
        for(int j=0;j<b;j++){
            char b1 = s2.charAt(j);
            map2.put(b1,map2.getOrDefault(b1,0)+1);
            if(j-i+1>a){
                char old = s2.charAt(i);
                map2.put(old,map2.get(old)-1);
                if(map2.get(old)==0){
                    map2.remove(old);
                }
                i++;    
            }
            if(map1.equals(map2)){
                return true;
            }
        }
        return false;
    }
}