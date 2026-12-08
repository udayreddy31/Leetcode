class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        helper(0,0,res,new StringBuilder(),n);
        return res;
    }
    void helper(int open,int close,List<String> res,StringBuilder curr,int n){
        if(curr.length()==2*n){
            res.add(curr.toString());
            return;
        }
        if(open<n){
            curr.append("(");
            helper(open+1,close,res,curr,n);
            curr.deleteCharAt(curr.length()-1);
        }
        if(close<open){
            curr.append(")");
            helper(open,close+1,res,curr,n);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}