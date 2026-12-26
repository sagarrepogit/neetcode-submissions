class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set= new HashSet<>();
        for(int i=0;i<emails.length;i++){
            String s=emails[i];
            String[] mail=s.split("@");
            String local=mail[0];
            String domain=mail[1];
            local=local.replace(".","");
            int plusIndex=local.indexOf('+');
            if(plusIndex!=-1){
                local=local.substring(0,plusIndex);
            }
            set.add(local+"@"+domain);
        }
        return set.size();
    }
}