class Solution {
    public String customSortString(String order, String s) {
        int orderLen = order.length();
        int sLen = s.length();
        int freq[] = new int[26];
        int freqs[] = new int[26];

        for (int i = 0; i < orderLen; i++) {
            freq[order.charAt(i) - 'a']++;
        }

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < sLen; i++) {
            char ch = s.charAt(i);
            freqs[ch - 'a']++;
            if (freq[ch - 'a'] == 0) {
                ans.insert(0, ch);
            } else {
                freq[ch - 'a'] = -1;
            }
        }

        for (int i = orderLen - 1; i >= 0; i--) {
            char ch = order.charAt(i);
            if (freq[ch - 'a'] == -1) {
                while (freqs[ch - 'a'] > 0) {
                    ans.insert(0, ch);
                    freqs[ch - 'a']--;
                }
            }
        }

        return ans.toString();
    }
}