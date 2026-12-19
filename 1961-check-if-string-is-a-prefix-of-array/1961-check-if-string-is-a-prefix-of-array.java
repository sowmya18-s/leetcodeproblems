class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            String ch=words[i];
            sb.append(ch);
            if(sb.length()==s.length()){
                if(s.equals(sb.toString())){
                    return true;
                }
            }
            if(sb.length()>s.length()){
                return false;
            }
        }
        return false;
    }
}