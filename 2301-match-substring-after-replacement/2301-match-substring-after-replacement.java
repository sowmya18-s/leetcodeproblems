class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> hm=new HashMap<>();
        for(char[] arr:mappings){
            hm.putIfAbsent(arr[0],new HashSet<>());
            hm.get(arr[0]).add(arr[1]);
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            boolean flag=true;
            for(int j=0;j<m;j++){
                char a=sub.charAt(j);
                char b=s.charAt(i+j);
                if(a==b){
                    continue;
                }
                else if(!hm.containsKey(a)||!hm.get(a).contains(b)){
                    flag=false;
                    break;
                }
            }
            if(flag){
                return true;
            }
        }
        return false;
    }
}