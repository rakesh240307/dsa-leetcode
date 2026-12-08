class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length()==1){
            return 0 ;
        }
        int left = 0 ;
        int right = s.length()-1;
        while(left<=right){
            if(s.charAt(left)==s.charAt(right)){
                return left; 
            }
            left++;
            right--;
        }
        return -1;
        
    }
}