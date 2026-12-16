class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0 ;
        int right = 0;
        int len = fruits.length;
        int maxFruits = 0;

        HashMap <Integer, Integer> map = new HashMap<>(); //ele, count

        while(right < len){
            map.put(fruits[right] , map.getOrDefault(fruits[right],0)+1);

            while(map.size() > 2){
                int ct = map.get(fruits[left]);
                if(ct-1 == 0){
                    map.remove(fruits[left]);
                }else{
                    map.put(fruits[left],ct-1);
                }
                left++;
            }

            if(map.size() <= 2){
                maxFruits = Math.max(maxFruits, right-left+1);
            }
            right++;
        }

        return maxFruits;
    }
}