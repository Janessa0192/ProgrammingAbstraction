class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int num : nums){
            mp.put(num,mp.getOrDefault(num,0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> mp.get(b)-mp.get(a));

        for(int val : mp.keySet()){
            pq.add(val);
        }

        int[] arr = new int[k];int j=0;

        for(int i=0;i<k;i++){
            arr[j++]=pq.poll();
        }

        return arr;
    }
}