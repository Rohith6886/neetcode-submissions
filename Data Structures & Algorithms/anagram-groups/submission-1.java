class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        for(String s :strs){
           char[] chars = s.toCharArray();
           Arrays.sort(chars);
           String key = new String(chars);
           map.computeIfAbsent(key, k-> new ArrayList<>())
              .add(s);
        }

        return map.entrySet()
                  .stream()
                  .map(es -> es.getValue())
                  .collect(Collectors.toList());


        
    }

        
    


    
}
