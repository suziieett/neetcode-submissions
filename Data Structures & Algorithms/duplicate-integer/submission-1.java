class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        HashSet<Integer> freqSet = new HashSet<>();

        for (int num : nums) {
            if (freqSet.contains(num)) {
                return true;
            }
            freqSet.add(num);
        }

        return false;
    }
}