class Solution {
    public int lengthOfLastWord(String s) {
        String[] st= s.split(" ");
        int len=st.length-1;
        String sb=st[len];
        return sb.length();
        
    }
}