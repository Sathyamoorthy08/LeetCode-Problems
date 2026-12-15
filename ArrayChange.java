class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hash = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hash.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++)
        {
            nums[hash.get(operations[i][0])] = operations[i][1];
            hash.put(operations[i][1],hash.get(operations[i][0]));
        }
        return nums;
    }
}
