public class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(s);
        }
        return new ArrayList<>(res.values());
    }
}




// class Solution {
//     public List<List<String>> groupAnagrams(String[] strs) {
        
//         HashMap<String, List<String>> hashMap = new HashMap<>();

//         for (String str : strs) {
//             char[] charArray = str.toCharArray();
//             Arrays.sort(charArray);

//             String sortedString = new String(charArray);

//             if (!hashMap.containsKey(sortedString)) {
//                 hashMap.put(sortedString, new ArrayList<>());
//             }
//             hashMap.get(sortedString).add(str);

//         }
//         return new ArrayList<>(hashMap.values());
//     }
// }
