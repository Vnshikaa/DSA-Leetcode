class Solution {
    public long minimumSteps(String s) {
        long swap=0;
        long blackball=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            
            if(ch=='1'){
                blackball++;

            }
            else{
                swap=swap+blackball;
            }
        }
        return swap;
    }
}