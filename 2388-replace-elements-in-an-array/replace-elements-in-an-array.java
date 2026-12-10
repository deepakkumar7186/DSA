class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // for(int i = 0 ; i < nums.length ; i++){
        //     for(int j = 0 ; j < operations.length ; j++){
        //         for(int k = 0 ; k < operations[0].length ; k++){
        //             if(operations[j][k] == nums[i] && k == 0){
        //                 nums[i] = operations[j][k+1];
        //             }
        //         }
        //     }
        // }
        // return nums;
        Map<Integer, Integer> indexMap = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            indexMap.put(nums[i], i);
        }
        for(int[] op : operations){
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexMap.get(oldVal);
            nums[idx] = newVal;
            indexMap.put(newVal, idx);
        }
        return nums;
    }
}