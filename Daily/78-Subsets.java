class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        List<Integer> box = new ArrayList<>();
        backtrack(nums,results,box,0);
        return results;
    }

    public static void backtrack(int[] nums, List<List<Integer>> result, List<Integer> box, int index)
    {
        

        if(index==nums.length){
            result.add(new ArrayList<>(box));
            return ;
        }

        box.add(nums[index]);
        backtrack(nums, result, box,index+1);
        box.remove(box.size()-1);
        backtrack(nums,result, box,index+1);
    }
}