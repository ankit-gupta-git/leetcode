class Solution {
    public boolean containsDuplicate(int[] nums) {

        //brute force
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 1; i++) {
            if(nums[i] == nums[i + 1]) {
                return true;
            }
        }

        // Map<Integer, Integer> hm = new HashMap<Integer, Integer>();

        // for(int i = 0; i < nums.length; i++) {
        //     if(hm.containsKey(nums[i])){
        //         return true;
        //     } else {
        //         hm.put(nums[i], i);
        //     }
        // }
        return false;
    }
}