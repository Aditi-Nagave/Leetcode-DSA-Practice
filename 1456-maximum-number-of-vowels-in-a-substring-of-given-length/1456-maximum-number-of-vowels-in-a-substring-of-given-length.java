class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int maxVowels = 0;
        int n = s.length();

        for(int i = 0 ; i<k ; i++){
            if (isVowel(s.charAt(i))){
                count++;
            }
        }
        maxVowels = count;
        int left = 0;
        int right = k;

        while(right < n){
            if(isVowel(s.charAt(left))){
                count--;
            }
            if(isVowel(s.charAt(right))){
                count++;
            }

            maxVowels = Math.max(maxVowels, count);

            left++;
            right++;
        }
        return maxVowels;
    }

    public boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
}