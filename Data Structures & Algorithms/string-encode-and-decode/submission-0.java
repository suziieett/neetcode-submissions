class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty() || strs == null) {
            return "";
        }

        StringBuilder encodedString = new StringBuilder();
        for (String str : strs) {
            encodedString.append(str.length()).append("#").append(str);
        }
        return encodedString.toString();
    }

    public List<String> decode(String str) {
        
        List<String> decodedString = new ArrayList<>();
        
        if (str.isEmpty() || str == null) {
            return decodedString;
        }

        int i = 0;
        while (i < str.length()) {
            int slashIndex = str.indexOf('#',i);

            int stringLenght = Integer.parseInt(str.substring(i, slashIndex));
           
            String substring = str.substring(slashIndex + 1, slashIndex + 1 + stringLenght);
            
            decodedString.add(substring);
            
            i = slashIndex + 1 + stringLenght;

        }
        return decodedString;
    }
}
