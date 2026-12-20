class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if(m<n) return false;

        int[] s1freq = new int[26];
        int[] s2freq = new int[26];

        for(int i = 0 ; i<n ; i++){
            s1freq[s1.charAt(i) - 'a']++;
        }

        int left = 0;
        int right = 0;

        while(right < m){
            s2freq[s2.charAt(right) - 'a']++;

            if(right - left +1 == n){
                if(Arrays.equals(s1freq, s2freq)){
                    return true;
                }

                s2freq[s2.charAt(left) -'a']--;
                left++;
            }
            right++;

        }
        return false;
    }
}