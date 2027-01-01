class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        List <Integer> res = new ArrayList <>();
        Arrays.sort (nums);

        int currElement = nums[0];
        int frequency = 0;
        int threshold = (nums.length/3) + 1; //more than n/3 
        

        for (int i = 0; i < nums.length ; i++){

            if (currElement != nums[i]){
                frequency = 1; 
                currElement = nums[i];
            
            }
            else frequency ++;

            if (frequency == threshold) {
                res.add(nums[i]);
            }

        }
        return res;
       
    }
}