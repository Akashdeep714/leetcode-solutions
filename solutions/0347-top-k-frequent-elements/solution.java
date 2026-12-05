class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // approach HashMap
        // heap -> min , k size
        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>((e1,e2) -> map.get(e1) - map.get(e2));

        // <4:1 , 1:3 , 2:2 , 3:1>
        for(int num: map.keySet()){
            heap.add(num);

            if(heap.size() >k){
                heap.poll();
            }
        }

        // <1, 2>
        int [] res = new int[k];

        for(int i=0; i<k;i++){
            res[i] = heap.poll();
        }

        return res;
    }
}