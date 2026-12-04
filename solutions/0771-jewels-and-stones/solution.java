class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        // set from jewels
        // iterate through our stones and update count
        // jewels ="aA" , stones = "aAAbbbb"
        Set<Character> set = new HashSet<>();

        for(char c : jewels.toCharArray()){
            set.add(c);
        }

        int count = 0;

        for(char stone : stones.toCharArray()){
            if(set.contains(stone)){
                count = count+1;
            }
        }

        return count;
    }
}