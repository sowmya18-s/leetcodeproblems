//https://www.youtube.com/watch?v=dmYiOfy8a-k
class Solution {
    public HashMap<Character, String> mapping() {
        HashMap<Character, String> hm = new HashMap<>();
        hm.put('2', "abc");
        hm.put('3', "def");
        hm.put('4', "ghi");
        hm.put('5', "jkl");
        hm.put('6', "mno");
        hm.put('7', "pqrs");
        hm.put('8', "tuv");
        hm.put('9', "wxyz");

        return hm;
    }
    HashMap<Character, String> hm = mapping();
    public void generate(int index,String s,String digits,List<String> ans){
        if(index==digits.length()){
            ans.add(s);
            return;
        }
        String letters=hm.get(digits.charAt(index));
        for(char letter:letters.toCharArray()){
            generate(index+1,s+letter,digits,ans);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length() == 0) {
            return ans;
        }
        generate(0,"",digits,ans);
        return ans;
    }
}