class Solution {
    public String reformat(String s) {
        int len = s.length(), alphabets = 0, numbers = 0, idx1 = 0, idx2 = 1;
        StringBuilder ans = new StringBuilder(" ".repeat(len));

        for (char ch : s.toCharArray()) {
            if (isAlphabet(ch))
                alphabets++;
            else
                numbers++;
        }

        if (Math.abs(alphabets - numbers) > 1)
            return "";

        for (char ch : s.toCharArray()) {
            if (alphabets > numbers) {
                if (isAlphabet(ch)) {
                    ans.setCharAt(idx1, ch);
                    idx1 += 2;
                } else {
                    ans.setCharAt(idx2, ch);
                    idx2 += 2;
                }
            } else {
                if (isNumber(ch)) {
                    ans.setCharAt(idx1, ch);
                    idx1 += 2;
                } else {
                    ans.setCharAt(idx2, ch);
                    idx2 += 2;
                }
            }
        }

        return ans.toString();
    }

    public boolean isAlphabet(char ch) {
        return ch >= 'a' && ch <= 'z';
    }

    public boolean isNumber(char ch) {
        return ch >= '0' && ch <= '9';
    }
}