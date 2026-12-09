class Solution {
    public boolean isPalindrome(String s) {
        
        String trimmed = s.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for(char c : trimmed.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }
        }
        trimmed = sb.toString();
        int l = 0;
        int r = trimmed.length()-1;
        while(l<r){
                 if(trimmed.charAt(l)==trimmed.charAt(r)){
                    l++;
                    r--;
                }else{
                    return false;
                }
        }
        return true;
        
    }
}
