class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // ✅ Edge case handling
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }

        // Step 1: Frequency map
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        // Adjust k if greater than unique elements
        k = Math.min(k, count.size());

        // Step 2: Buckets (lazy initialization)
        List<Integer>[] freq = new List[nums.length + 1];

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int num = entry.getKey();
            int frequency = entry.getValue();

            if (freq[frequency] == null) {
                freq[frequency] = new ArrayList<>();
            }
            freq[frequency].add(num);
        }

        // Step 3: Collect top k
        int[] res = new int[k];
        int index = 0;

        for (int i = freq.length - 1; i >= 0 && index < k; i--) {
            if (freq[i] != null) {
                for (int num : freq[i]) {
                    res[index++] = num;
                    if (index == k) {
                        return res;
                    }
                }
            }
        }

        return res;
    }
}


        // HashMap<Integer, Integer> count = new HashMap<>();
        // for (int num : nums) {
        //     count.put(num, count.getOrDefault(num, 0) + 1);
        // }

        // PriorityQueue<int[]> priorityQueue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
        //     int key = entry.getKey();
        //     int value = entry.getValue();

        //     priorityQueue.offer(new int[]{value, key});

        //     if (priorityQueue.size() > k) {
        //         priorityQueue.poll();
        //     }
        // }

        // int[] res = new int[k];
        // for (int i = 0; i < k; i++) {
        //     res[i] = priorityQueue.poll()[1];

        // }
        // return res;
//     }
// }
