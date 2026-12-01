class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        Set<Integer>seen = new HashSet<>();
        Map<Integer,Integer>mapo = new HashMap<>();
        int thres = n/3+1;
        for(int num : nums){
            int count = mapo.getOrDefault(num,0)+1;
            mapo.put(num,count);

            if(count == thres){
                seen.add(num);
            }
        }
        return new ArrayList<>(seen);
        
               
    }
}
