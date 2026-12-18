class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String input : strs) {
            char[] ch = input.toCharArray();
            Arrays.sort(ch);
            String newWord = Arrays.toString(ch);
            if (map.containsKey(newWord))
                map.get(newWord).add(input);
            else {
                List<String> words = new ArrayList<>();
                words.add(input);
                map.put(newWord, words);
            }
        }

        for (Map.Entry<String, List<String>> entryValues : map.entrySet()) {
            if (entryValues.getValue().size() > 0) {
                result.add(entryValues.getValue());
            }
        }
        return result;
    }
}
