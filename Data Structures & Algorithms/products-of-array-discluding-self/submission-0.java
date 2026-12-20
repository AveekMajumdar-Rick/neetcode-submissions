class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        //initialize to temp
        for (int i=0; i<n; i++) {
            temp[i] = 1;
        }
        int p = 1;
        for (int i=0; i<n; i++) {
            temp[i] = p;
            p = p * nums[i];
        }
        int j = 1;
        for (int i=n-1; i>=0; i--){
            temp[i] = temp[i] * j;
            j = j * nums[i];
        }

        return temp;

    }
}  
