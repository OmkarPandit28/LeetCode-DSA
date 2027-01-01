class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<> ();
        for (int i = 0; i < nums.length; i++){
            int cute = target - nums[i];

            if(map.containsKey(cute)){
                return new int[] {map.get(cute),i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}