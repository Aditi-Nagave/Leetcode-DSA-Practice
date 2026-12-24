class Solution {
    public boolean isAnagram(String s, String t) {
        int sLen = s.length();
        int tLen = t.length();

        if(sLen != tLen){
            return false;
        }

        int[] sFreq = new int[26];
        int[] tFreq = new int[26];

        for(int i = 0 ; i<sLen ; i++){
            sFreq[s.charAt(i)-'a']++;
            tFreq[t.charAt(i)-'a']++;
        }
        return Arrays.equals(sFreq,tFreq);
        
    }
}