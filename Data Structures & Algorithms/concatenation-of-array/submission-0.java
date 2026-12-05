class Solution {
    public int[] getConcatenation(int[] nums) {
        int s = nums.length*2;
        int[] ans = new int[s];
        int j =0;

        for(int i =0; i<s; i++){
            if(i<nums.length){
                ans[i] = nums[i];
            }
            else{
                ans[i]= nums[j];
                j++;
            }
            
        }
        return ans;
        
    }
}