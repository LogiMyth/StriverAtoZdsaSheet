class Solution {
    public int maxDepth(String s) {
        int OpenBracket = 0;
        int result = 0;

        for(char a : s.toCharArray()){
            if(a == '('){
                OpenBracket++;
            }
            else if(a == ')'){
                OpenBracket--;
            }
            result = Math.max(OpenBracket, result);
        }
        return result;
    }
}
