class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> set = new HashSet <>();
        int longest=1;
        if(nums.length==0)return 0;
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int num:set){
            if(set.contains(num-1)){
                continue;
            }
            int count =1;
            while(set.contains(num+1)){
                count++;
                num++;
            }
            if(count>longest){
                longest=count;
            }
        }
        return longest;
    }
}