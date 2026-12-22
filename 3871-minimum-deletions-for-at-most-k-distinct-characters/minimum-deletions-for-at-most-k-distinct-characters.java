class Solution {
    public int minDeletion(String s, int k) {
        int distinctCharacters = 0, ans = 0;
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] == 0)
                distinctCharacters++;

            freq[ch - 'a']++;
        }

        if (distinctCharacters <= k)
            return 0;
        int deletionsNeeded = distinctCharacters - k;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> freq[a] - freq[b]);

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0)
                pq.add(i);
        }

        while (deletionsNeeded > 0) {
            ans += freq[pq.poll()];
            deletionsNeeded--;
        }

        return ans;
    }
}