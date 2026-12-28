class Solution {
    public boolean isPalindrome(String s) {
           int left = 0;
    int right = s.length() - 1;
    while (left < right) {
      char chright = s.charAt(right);
      char chleft = s.charAt(left);
      if (!Character.isLetterOrDigit(chleft)) {
        left++;
      } else if (!Character.isLetterOrDigit(chright)) {
        right--;
      } else {
        if (Character.toLowerCase(chleft) != Character.toLowerCase(chright)) {
          return false;
        }
        left++;
        right--;
      }
    }
    return true;


        
    }
}