class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]","");
        s =s.toLowerCase();
        int left=0, right=s.length()-1;
        char[] c = s.toCharArray();
        for (int i=0;i<c.length/2;i++){
            if(c[left]==c[right]){
                left++;
                right--;
            }else{
                return false;
            }
        }return true;      
    }
}