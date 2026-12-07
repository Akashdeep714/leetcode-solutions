class RandomizedSet {
    // map -> ele-idx
    // list -> ele 
    Map<Integer,Integer> map;
    List<Integer> list;
    Random rand;

    //      r.  r.  i. g.  r.  i.
    // [[],[0],[0],[0],[],[0],[0]]
    public RandomizedSet() {
        map = new HashMap<>();
        list = new ArrayList<>();
        rand = new Random();
    }
    
    // <0:0>
    // [0]
    public boolean insert(int val) {
        if(map.containsKey(val)){
            return false;
        }

        int idx = list.size();
        map.put(val,idx);
        list.add(list.size(),val);
        return true;
    }
    
    // <0:0>
    // [0]
    public boolean remove(int val) {
        if(!map.containsKey(val)){
            return false;
        }

        // {3:0, 4:1, 5:2, 6:3}
        // 3 , 6, 5, 6
        // 4
        int idx = map.get(val); //1
        int lastIdx = list.size() - 1;
        int lastEle = list.get(list.size() - 1);
        list.set(idx, lastEle);
        list.remove(list.size() - 1);
        map.remove(val);

        if(idx != lastIdx){
            map.put(lastEle, idx);
        }
        return true;
    }
    
    public int getRandom() {
        int idx = rand.nextInt(list.size());
        return list.get(idx);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */