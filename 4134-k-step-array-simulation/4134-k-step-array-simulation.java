class Solution {
    
    public int[] simulateArray(int[] nums, int k) {
        
        if(k==0){
            return nums;
        }
        int n=nums.length;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            if((i<n-1 && nums[i]<=nums[i+1])&&(i>0 &&nums[i]>nums[i-1])){
                arr[i]=nums[i];
            }
            else if(i>0 &&nums[i]>nums[i-1]){
                arr[i]=nums[i]+1;
                
            }
            else if(i<n-1 && nums[i]<=nums[i+1]){
                arr[i]=nums[i]-1;
            }
            else{
                arr[i]=nums[i];
            }
       
        }
         k--;

        return simulateArray(arr,k);
        
    }
    
}