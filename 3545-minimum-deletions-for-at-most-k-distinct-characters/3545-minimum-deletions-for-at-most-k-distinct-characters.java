class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> al=new ArrayList<>(hm.values());
        Collections.sort(al);
        int count=0;
        while(al.size()>k){
            count+=al.get(0);
            al.remove(0);
        }
        return count;
    }
}