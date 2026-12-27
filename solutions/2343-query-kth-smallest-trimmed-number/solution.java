class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int [] res = new int[queries.length];

        // nums = ["102","473","251","814"],
        //           j
        // queries = [[1,1],[2,3],[4,2],[1,2]]
        // 
        // [2,0,0,0]
        //. i
        // k = 1
        // trim = 1
        // [<2,0>, <3,1>, <1,2>, <4,3>]
        // [<1,2>, <2,0>, <3,1>, <4,3>]
        // ele = <1,2>
        // 2

        // q->m
        // nums->n
        // T: O(m + m.(n.l + n.logn.l))
        // T: O(m.n.logn.l)
        // S: O(n.l)
        for(int i =0;i < queries.length;i++){
            int k = queries[i][0];
            int trim = queries[i][1];

            List<Pair<String,Integer>> list = new ArrayList<>();

            for(int j=0;j<nums.length;j++){
                // 4986
                // n = 4
                // trim = 3
                // 986
                int sub = nums[j].length() - trim;
                list.add(new Pair<String,Integer>(nums[j].substring(sub),j));
            }

            Collections.sort(list,(a,b) -> a.getKey().compareTo(b.getKey()));

            Pair<String,Integer> ele = list.get(k - 1);

            res[i] = ele.getValue();
        }
        return res;
    }
}