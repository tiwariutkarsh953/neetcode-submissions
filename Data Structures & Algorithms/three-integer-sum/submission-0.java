class Solution {
    public List<List<Integer>> threeSum(int[] nums) 
    {
        HashSet<List<Integer>> result=new HashSet<>();
        for(int i=0;i<nums.length-2;i++)
        {
            HashMap<Integer,Integer> map=new HashMap<>();
            for(int j=i+1;j<nums.length;j++)
            {
                int target=-(nums[i]+nums[j]);
                if(map.containsKey(target))
                {
                    List<Integer> triplet=Arrays.asList(nums[i],nums[j],target);
                    Collections.sort(triplet);
                    result.add(triplet);
                }
                map.put(nums[j],j);
            }

        }
        return new ArrayList<>(result);


        
    }
}
