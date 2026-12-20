class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m = s.length();
        int n = p.length();
        List<Integer> ans = new ArrayList<>();

        if(m<n) return ans;

        int[] pFreq = new int[26];
        int[] sFreq = new int[26];

        for(int  i = 0; i<n ; i++){
            pFreq[p.charAt(i) - 'a']++;
        }

        int left = 0;
        int right = 0;

        while(right < m){
            sFreq[s.charAt(right) - 'a']++;

            if(right - left + 1 == n){
                if (Arrays.equals(pFreq, sFreq)) {
                    ans.add(left);
                }

                sFreq[s.charAt(left) - 'a']--;
                left++;
            }
            right++;
        }
     return ans;
    }
}