class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> ans = new ArrayList<>();

        int n = words.length;

        ans.add(words[0]);

        for(int i = 1; i < n; i++) {

            int[] first = new int[26];
            int[] second = new int[26];

            if(words[i-1].length() != words[i].length()) {
                ans.add(words[i]);
                continue;
            }

            int index = 0;

            while(index < words[i].length()) {
                first[words[i-1].charAt(index)-'a']++;
                second[words[i].charAt(index)-'a']++;

                index++;
            }

            if(!Arrays.equals(first, second)) {
                ans.add(words[i]);
            }
        }

        return ans;
    }
}