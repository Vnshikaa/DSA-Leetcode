class Solution {
    public String longestPalindrome(String s) {
        int initial=0,final_max=0;
        for(int i=0;i<s.length();i++){
            int odd=palindrome(s,i,i);
            int even=palindrome(s,i,i+1);
            int curr_maxi=Math.max(odd,even);
            if(curr_maxi>final_max){
                final_max=curr_maxi;
                initial=i-(final_max-1)/2;
            }
        }
        return s.substring(initial,initial+final_max);
    }
    int palindrome(String s,int left,int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
}



