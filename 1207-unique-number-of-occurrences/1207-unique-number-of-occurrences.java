class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i : arr){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        Set<Integer> seen = new HashSet<>();

        seen.addAll(map.values());
        return seen.size() == map.size();
    }
}