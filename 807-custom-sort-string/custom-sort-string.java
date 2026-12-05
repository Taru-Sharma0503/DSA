class Solution {
    public String customSortString(String order, String s) {
        int orderLen = order.length();
        int sLen = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < orderLen; i++) {
            map.put(order.charAt(i), i);
        }

        StringBuilder ans = new StringBuilder(s);
        for (int i = 0; i < sLen - 1; i++) {
            for (int j = i + 1; j < sLen; j++) {
                char ch1 = ans.charAt(i);
                char ch2 = ans.charAt(j);

                if (!map.containsKey(ch2) || !map.containsKey(ch1))
                    continue;
                if (map.get(ch2) < map.get(ch1)) {
                    ans.setCharAt(i, ch2);
                    ans.setCharAt(j, ch1);
                }
            }
        }

        return ans.toString();
    }
}