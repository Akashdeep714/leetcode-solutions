class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        // Count SORT optimized
        
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int num: arr){
            min = Math.min(min,num);
            max = Math.max(max,num);
        }  

        int shift = min;
        max = max - shift;

        // 1. creating the counts array
        int [] counts = new int[max + 1];

        for(int num : arr){
            counts[num - shift] = 1;
        } 

        // fill our result array
        int prev = -1;

        List<List<Integer>> res = new ArrayList<>();

        int minDiff = Integer.MAX_VALUE;

        for(int curr=0;curr <= max;curr++){
            if(counts[curr] == 0){
                continue;
            }

            if(prev == -1){
                prev = curr;
                continue;
            }

            int diff = curr - prev;

            if(diff == minDiff){
                res.add(Arrays.asList(prev + shift,curr + shift));
            }else if(diff < minDiff){
                minDiff = diff;
                res = new ArrayList<>();
                res.add(Arrays.asList(prev + shift,curr + shift));
            }else{
                //ignore
            }

            prev = curr;
        }

        return res;
    }
}