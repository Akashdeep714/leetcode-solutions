class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int w = nums[0].length();

        int res [] = new int[queries.length];

        List<int[]> list = new ArrayList<>(w);

        // radiax sort
        // 0 -> 102
        // 1 -> 473
        // 2 -> 251
        // 3 -> 814

        int [] curr = new int[nums.length];

        for(int i =0;i<nums.length;i++){
            curr[i] = i;
        }
        // T: O(q + w + n + w.n)
        // S: O(w.n)
        for(int i=1;i <= w;i++){
            // create counts array
            int [] counts = new int[10];

            for(int c: curr){
                // n = 3
                // i = 1
                // 2
                // nums[c].charAt(w-1) -> '2' - '0'
                int eleIdx = nums[c].charAt(w - i) - '0';
                counts[eleIdx]= counts[eleIdx] + 1;
            }

            // 2. store start indices in counts
            int startIdx = 0;

            // 0 -> 102 -> 2
            // 1 -> 473 -> 0
            // 2 -> 251 -> 1
            // 3 -> 814 -> 3
            // [0,1,1,1,1,0,0,0,0,0]
            for(int j=0;j < counts.length;j++){
                int temp = counts[j];
                counts[j] = startIdx;
                startIdx = startIdx + temp;
            }
            
            int [] next = new int[nums.length];

            for(int k=0;k < curr.length;k++){
                int idx = curr[k];

                int eleIdx = nums[idx].charAt(w - i) - '0';
                int t = counts[eleIdx];
                next[t] = idx;
                counts[eleIdx] = counts[eleIdx] + 1;
            }
            
            curr = next;

            list.add(curr.clone()); 
        }

        for(int i = 0; i < queries.length;i++){
            int [] query = queries[i];
            int k = query[0];
            int trim = query[1];

            res[i]= list.get(trim - 1)[k - 1];
        }
        return res;
    }
}