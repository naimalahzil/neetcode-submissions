class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int res[] = new int[k];
        if(nums.length == 0 || k == 0){
            return new int[]{};
        }
        int count = 0;
        Map <Integer,Integer> freq = new HashMap<>();
        for(int n : nums){
            freq.put(n, freq.getOrDefault(n, 0)+1);
        } 
        for (int i = 0; i<k;i++){
            int bestKey = 0;
            int bestCount = 0;
            for(Map.Entry<Integer,Integer> e : freq.entrySet()){
                if(e.getValue()>bestCount){
                    bestCount = e.getValue();
                    bestKey = e.getKey();
                }
                
            }
            res[i]=bestKey;
            freq.remove(bestKey);
        }
        return res;

    }
}
