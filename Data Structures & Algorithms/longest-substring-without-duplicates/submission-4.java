class Solution {
    public int lengthOfLongestSubstring(String s) {
         if(s.isEmpty()){
            return 0;
         }

         Set<Character> set = new HashSet<>();
         int p1 = 0;
         set.add(s.charAt(0));
         int p2 =1;
         int longestSubString = 1;
       

         while(p1<=p2 &&p2<s.length()){
            char currChar = s.charAt(p2);

            if(!set.contains(currChar)){
                set.add(currChar);
                p2++;
                
            }else{
               // longestSubString = Math.max(longestSubString,set.size());
                set.remove(s.charAt(p1));
                p1++;
                

            }

            longestSubString = Math.max(longestSubString,set.size());
             //System.out.println(set);
         }
        
         return longestSubString;


    }
}
