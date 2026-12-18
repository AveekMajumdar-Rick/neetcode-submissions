class Solution {
    public int[] topKFrequent(int[] arr, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int size = arr.length;
        for (int i = 0; i < size; i++) {
            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else
                map.put(arr[i], 1);
        }
        List<int[]> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            list.add(new int[] {value, key});
        }
       
        list.sort((a,b) -> b[0] - a[0]);
        int[] result = new int[k];
        
        for( int j = 0; j<k; j++) {
            result[j] = list.get(j)[1];
        }

        return result;
    }
}
