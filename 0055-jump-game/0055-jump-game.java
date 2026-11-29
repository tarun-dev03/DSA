class Solution {
    public boolean canJump(int[] nums) {
        return jump(nums);
    }
    public boolean jump(int[] arr){
        int maxidx = 0;
        for(int i = 0;i < arr.length ; i++){
            if(i > maxidx) return false;
            maxidx = Math.max(maxidx,i+arr[i]) ;
        }
        return true;
    }
}