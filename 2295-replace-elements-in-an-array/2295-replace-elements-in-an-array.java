import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIndex = new HashMap<>(nums.length);
        
        // Store initial value -> index mapping
        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i], i);
        }
        
        // Apply each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = valToIndex.get(oldVal);
            nums[idx] = newVal;
            
            valToIndex.remove(oldVal);
            valToIndex.put(newVal, idx);
        }
        
        return nums;
    }
}