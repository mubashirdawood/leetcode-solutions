import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        // 1. Count frequency of each lowercase letter
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // 2. Sort frequencies in ascending order
        Arrays.sort(freq);

        // 3. Keep the k most frequent characters and delete the rest
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}