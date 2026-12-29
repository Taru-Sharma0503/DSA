class Solution {
    List<String> ans = new ArrayList<>();

    void backtrack(int idx, String digits, StringBuilder temp, HashMap<Character, String> map) {
        if (idx == digits.length()) {
            ans.add(temp.toString());
            return;
        }
        char digit = digits.charAt(idx);
        String letters = map.get(digit);
        for (int i = 0; i < letters.length(); i++) {
            char ch = letters.charAt(i);
            temp.append(ch);
            backtrack(idx + 1, digits, temp, map);
            temp.deleteCharAt(temp.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {
        HashMap<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        StringBuilder temp = new StringBuilder();
        backtrack(0, digits, temp, map);
        return ans;
    }
}