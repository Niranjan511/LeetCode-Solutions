class Solution {
    public static boolean isPalindrome(int x) {
        int copy=x;
        int reverse=0,rem;
        while(x>0){
            rem=x%10;
            reverse=reverse*10+rem;
            x=x/10;
        }
        if(reverse==copy){
            return true;
        }
        else {
            return false;
        }
        
        }
}
