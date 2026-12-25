class Solution {
    public int longestPalindrome(String s) {
        HashSet <Character> set= new HashSet<>();
        int len=0;
        for(char st:s.toCharArray()){
            if(set.contains(st)){
                set.remove(st);
                len+=2;
            }
            else{
                set.add(st);
            }

        }
        if(!set.isEmpty()){
            len++;
        }
        return len;
        
    }
}