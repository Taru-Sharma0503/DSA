class Solution {
    public int minimumRecolors(String blocks, int k) {
        int minOperations = Integer.MAX_VALUE, whiteCount = 0, s = 0, e = 0, len = blocks.length();

        while (e < len) {
            char ch = blocks.charAt(e);
            if(ch=='W') whiteCount++;
            
            if (e - s + 1 == k) {
                minOperations = Math.min(minOperations, whiteCount);
                if (blocks.charAt(s) == 'W')
                    whiteCount--;
                s++;
            } 
            e++;
        }

        return minOperations;
    }
}