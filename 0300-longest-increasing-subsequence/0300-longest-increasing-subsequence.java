import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        
        for (int num : nums) {
            int idx = Collections.binarySearch(tails, num);
            
            // If not found, binarySearch returns -(insertion point) - 1
            if (idx < 0) {
                idx = -(idx + 1);
            }
            
            if (idx == tails.size()) {
                tails.add(num);
            } else {
                tails.set(idx, num);
            }
        }
        
        return tails.size();
    }
}