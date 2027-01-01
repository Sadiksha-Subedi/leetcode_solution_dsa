class Solution {
    public int maxProduct(int[] nums) {
        int maxPdt = -10 ;
        int prefix = 1;
        int suffix = 1;
        int n = nums.length;

        for(int i = 0; i < n; i++){
            prefix *= nums[i];
            suffix *= nums[n-1-i];
            maxPdt = Math.max(maxPdt, Math.max(prefix, suffix));
            if (suffix == 0) suffix = 1;
            if (prefix == 0) prefix = 1;
        }
        return maxPdt;
        
    }
}