class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map= new HashMap<>();
        int[] result = new int[k];
       
        for(int n: nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }
        for(int i=0;i<k;i++){
             int bestNumber =0;
             int bestCount=0;
        for(Map.Entry<Integer,Integer> entry :map.entrySet()){
            if(entry.getValue()>bestCount){
                bestNumber= entry.getKey();
                bestCount=entry.getValue();
            }
        }
        result[i]=bestNumber;
        map.remove(bestNumber);
    }
    return result;
}
}
