class Solution {
    public boolean isPalindrome(int x) {
        int rev =0;
        int orig = x;
        boolean result=false;
        if(x<0){
            result =false;
        }
        else {
        while (x != 0) {
            int b = x % 10;
            rev = rev * 10 + b;
            x /= 10;
        }
        if (rev == orig){
            result = true;
        }
        else {
           result=false;
        }
        }

   return result; }
}