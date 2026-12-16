class Solution {
    public int beautySum(String s) {
        int l=0,r=0;
        int count=0;
        for(int i=0;i<s.length();i++){
            HashMap<Character,Integer> hm=new HashMap<>();
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                hm.put(ch,hm.getOrDefault(ch,0)+1);
                if(hm.size()>=2){
                    int max=Integer.MIN_VALUE;
                    int min=Integer.MAX_VALUE;
                    for(Map.Entry<Character,Integer> e:hm.entrySet()){
                        if(e.getValue()>max){
                            max=e.getValue();
                        }
                        if(e.getValue()<min){
                            min=e.getValue();
                        }
                    }
                    count+=max-min;
                }
            }
        }
        return count;
    }
}