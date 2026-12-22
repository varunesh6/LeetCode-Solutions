class Solution {
    public int trap(int[] h) {
        int left =0,right =h.length-1;
        int leftmax =0, rightmax=0,water =0;
        while(left<right){
            if(h[left]<h[right]){
                leftmax = Math.max(leftmax,h[left]);
                water += leftmax - h[left];
                left++;
            }
             else{
                rightmax = Math.max(rightmax,h[right]);
                water += rightmax - h[right];
                right--;

            }
        }
        return water;
    }
}