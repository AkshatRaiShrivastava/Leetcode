class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length-1;
        Arrays.sort(nums);
        int closestSum = nums[0]+nums[1]+nums[2];
        for(int i = 0; i <= n; i++){
            int j = i+1;
            int k = n;
            while(j<k){
                int currentSum = nums[i] + nums[j] + nums[k];
                
                if(Math.abs(currentSum-target) < Math.abs(closestSum-target)){
                    closestSum = currentSum;
                }
                if(currentSum < target){
                    j++;
                }
                else if(currentSum > target){
                    k--;
                }
                else{
                    return currentSum;
                }
            }
        }
        return closestSum;
    }
}