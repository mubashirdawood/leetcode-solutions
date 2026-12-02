class Solution {
    private Map<Integer, List<Integer>> indices;
    private Random rand;

    public Solution(int[] nums) {
        indices = new HashMap<>();
        rand = new Random();
        for (int i = 0; i < nums.length; i++) {
            indices.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int pick(int target) {
        List<Integer> list = indices.get(target);
        return list.get(rand.nextInt(list.size()));
    }
}