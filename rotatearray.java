class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length == 0) return;

        k = k % nums.length;
        int n=nums.length-1;
        int temp;
        int i;
        for(i=0;i<nums.length/2;i++){
            temp=nums[i];
            nums[i]=nums[n];
            nums[n]=temp;
            n--;
            
        }
        int l=k-1;
        for(i=0;i<k/2;i++){
            temp=nums[l];
            nums[l]=nums[i];
            nums[i]=temp;
            l--;
        }
        int m=nums.length-k;
        m/=2;
        m+=k;
        n=nums.length-1;
        for(i=k;i<m;i++){
            temp=nums[n];
            nums[n]=nums[i];
            nums[i]=temp;
            n--;
            
        }

    }
}
//another method 
class Solution {
    public void rotate(int[] nums, int k) {
        int len = nums.length;
        if (len <= 1) return;

        k %= len;
        if (k == 0) return;

        int left = 0, right = len - 1, temp;

        while (left < right) {
            temp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = temp;
        }

        left = 0;
        right = k - 1;

        while (left < right) {
            temp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = temp;
        }

        left = k;
        right = len - 1;

        while (left < right) {
            temp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = temp;
        }
    }
}