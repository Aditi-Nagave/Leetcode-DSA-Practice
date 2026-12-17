class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet <String> seen = new HashSet<>();
        HashSet <String> repeated = new HashSet<>(); 
        if (s.length()<10) return new ArrayList<>();

        int left = 0;
        int right = 10;

        while(right<=s.length()){
            String subString = s.substring(left,right);
            if(seen.contains(subString)){
                repeated.add(subString);
            }else{
                seen.add(subString);
            }
            left++;
            right++;
        }
        return new ArrayList<>(repeated);
        
    }
}