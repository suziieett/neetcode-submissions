class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap<Character, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);
            if (hashMap.containsKey(c)) {
                hashMap.put(c, hashMap.get(c) + 1);
            } else {
                hashMap.put(c, 1);
            }
        }
        for (int i = 0; i < t.length(); i++) {

            char c = t.charAt(i);
            if (hashMap.containsKey(c)) {
                int newFreq = hashMap.get(c) - 1;
                if (newFreq > 0) {
                    hashMap.put(c, hashMap.get(c) - 1);
                } else {
                    hashMap.remove(c);
                }

            } else {
                return false;
            }
        }
        if (hashMap.size() == 0) {
            return true;
        }


        return false;

        }
}
