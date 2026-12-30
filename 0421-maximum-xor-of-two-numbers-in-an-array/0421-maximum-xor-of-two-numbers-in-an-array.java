import java.util.HashSet;
import java.util.Set;

class Solution {
    public int findMaximumXOR(int[] nums) {
        int maxXor = 0;
        int mask = 0;

        // Check bits from 30 down to 0 (non-negative 32-bit integers)
        for (int i = 30; i >= 0; i--) {
            // Extend the mask to include the current bit
            mask |= (1 << i);

            Set<Integer> prefixes = new HashSet<>();
            for (int num : nums) {
                prefixes.add(num & mask);
            }

            // Greedily assume the current bit in the maximum XOR can be 1
            int candidate = maxXor | (1 << i);

            // If p1 ^ p2 == candidate, then p1 ^ candidate == p2
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ candidate)) {
                    maxXor = candidate;
                    break;
                }
            }
        }

        return maxXor;
    }
}