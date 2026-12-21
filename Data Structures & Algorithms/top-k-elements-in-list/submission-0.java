class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i:nums){
               map.put(i,map.getOrDefault(i,0)+1) ;
            
        }
        int[] result= new int[k];
        for(int i=0; i<k;i++){
            int maxKey=-1;
            int maxValue=Integer.MIN_VALUE;
            for(Map.Entry<Integer,Integer> e:map.entrySet()){
                if(e.getValue()>maxValue){
                    maxValue=e.getValue();
                    maxKey=e.getKey();
                }
            }result[i]=maxKey;
                map.remove(maxKey);
        }return result;


        
    }
}
