class Solution {
    public int firstMatchingIndex(String s) {
        int len = s.length();
        int start = 0, end = len - 1;
        while (start <= end) {
            if (s.charAt(start) == s.charAt(end))
                return start;
            start++;
            end--;
        }

        return -1;
    }
}