class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        for(int i =0;i <strs.length;i++){
            String s1 = strs[i];
            if(s1==null){
                continue;
            }
            List<String> anagrams = new ArrayList<>();
            anagrams.add(s1);
            map.put(s1,anagrams);
           for(int j =i+1;j<strs.length;j++){
            String s2 = strs[j];
            if(s2!=null && areAnagrams(s1,s2)){
                map.get(s1).add(s2);
                strs[j] = null;
            }

           }

        }

        for(Map.Entry<String, List<String>> entry : map.entrySet()){

            List<String> groupedAnagrams = entry.getValue();
            result.add(groupedAnagrams);

        }

        return result;

    }

        
    

    public boolean areAnagrams(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
         int[] chars = new int[26];

         for(int i =0;i<s1.length();i++){
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            chars[c1-'a'] = chars[c1-'a']+1;
            chars[c2-'a'] = chars[c2-'a']-1;
         }

         for(int j :chars){
            if(j>0){
                return false;
            }
         }
         
         return true;
        
    }
    
}
