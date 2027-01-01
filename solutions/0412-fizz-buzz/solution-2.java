class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> res = new ArrayList<>();

        Map<Integer,String> map = new HashMap<>();
        map.put(3 ,"Fizz");
        map.put(5 ,"Buzz");
        

        List<Integer> divisors = new ArrayList<>();
        divisors.add(3);
        divisors.add(5);
      
        

        for(int i = 1;i <= n;i++){
            String out = "";

            for(int j= 0;j < divisors.size();j++){
                if(i % divisors.get(j) == 0){
                    out = out + map.get(divisors.get(j));
                }
            }

            if(out == ""){
                out = Integer.toString(i);
            }

            res.add(out);
        }
        return res;
    }
}