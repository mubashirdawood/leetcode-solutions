class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            // i >> 1 shifts bits right by 1 (equivalent to i / 2)
            // i & 1 extracts the least significant bit (equivalent to i % 2)
            ans[i] = ans[i >> 1] + (i & 1);
        }
        
        return ans;
    }
}