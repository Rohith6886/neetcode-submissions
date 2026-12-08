class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int[] prefixArray = new int[n];
        int[] suffixArray = new int[n];
         int prefix = 1;
        //build prefix array
        for(int i =0;i<n;i++){
           
            if(i==0){
                prefixArray[i] = 1;
                continue;
            }
            prefix = prefix * nums[i-1];
            prefixArray[i] =  prefix ;
        }

       // System.out.println(Arrays.toString(prefixArray));
       
        //build suffix array
        int suffix = 1;
        for(int j=(n-1);j>=0;j--){
            if(j==(n-1)){
                suffixArray[j] =1;
                continue;
            }
            suffix = suffix * nums[j+1];
            suffixArray[j] = suffix;

        }

        // System.out.println(Arrays.toString(suffixArray));

        for(int k = 0 ;k<n;k++){
            result[k] = prefixArray[k] * suffixArray[k];
        }


        return result;
    }
}
