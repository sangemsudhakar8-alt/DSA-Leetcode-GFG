class Solution {
    private static final String[] KEYPAD ={
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz",
    };
    public List<String> letterCombinations(String digits) {
       List<String> res = new ArrayList<>();
       if(digits == null|| digits.isEmpty()){
        return res;
       } 
       backtrack(digits,0,new StringBuilder(),res);
       return res;
    }
    private void backtrack(String digits,int ind,StringBuilder curr,List<String> res){
        if(ind == digits.length()){
            res.add(curr.toString());
            return;
        }
        String letters = KEYPAD[digits.charAt(ind)-'0'];
        for(int i=0;i<letters.length();i++){
            curr.append(letters.charAt(i));
            backtrack(digits,ind+1,curr,res);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}