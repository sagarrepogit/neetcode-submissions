class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map= new HashMap<>();
        char[] first=s.toCharArray();
        char[] second=t.toCharArray();
        if(s.length()!=t.length()){
            return false;
        }
        for(char val:first){
            map.put(val,map.getOrDefault(val,0)+1);
            
        }
        for(char val:second){
            if(map.containsKey(val)&&(map.get(val)>0)){
                map.put(val,map.get(val)-1);
            }else return false;
        }
        return true;
    }
}