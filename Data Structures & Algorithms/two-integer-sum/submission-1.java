class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];

        Map<Integer,Integer> indexMap = new HashMap<>();

        for (int i=0; i<nums.length; i++){
            int complement = target - nums[i];
            
            Integer complementIndex = indexMap.get(complement);
            if (complementIndex != null) {
                return new int[]{complementIndex, i};
            }

            indexMap.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution found");
    }
}