class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // approach HashMap
        // buckets
        Map<Integer,Integer> map = new HashMap<>();

        int max=1;

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
            max=Math.max(max,map.get(num));
        }

        // 3
        // 1 , 2 , 3
        List<Integer> [] list = new ArrayList[max + 1];
        // [4,1,1,1,2,2,3]
        for(int i=0;i<max + 1;i++){
            list[i] = new ArrayList<>();
        }

        // 1: [4,3], 2: [2], 3: [1]
        // <4:1 , 1:3 , 2:2 , 3:1>
        for(int num: map.keySet()){
            int freq = map.get(num);
            list[freq].add(num);
        }

        // <1, 2>
        int n = nums.length;
        int [] res = new int[n];
        int m = 0;
        // res = [1,2,3,4]
        // top = [1,2]
        for(int i= max;i >= 1;i--){
            int size = list[i].size();

            int j = size - 1;

            while(j >= 0){
                res [m]= list[i].get(j);
                j = j - 1;
                m = m + 1;

            }
        }

        int [] top= new int[k];

        for(int i=0; i < k;i++){
           top [i]= res[i];
        }

        return top;
    }
}