package Stack;

public class Question_6 {
    class Solution {
    public int longestValidParentheses(String s) {

        int open=0;
        int close=0;
        int maxlen=0;

        //left to right case
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                open++;
            }
            else{
                close++;
            }
            //check invalid or valid case
            if(close>open){
                //invalid
                //reset
                open=0;
                close=0;
            }
            else if(open == close){
                //valid
                maxlen=Math.max(maxlen,2*close);
            }
        }
        //right to left
        open=0;
        close=0;
        for(int i=s.length()-1;i>=0;i--){
            char ch = s.charAt(i);
            if(ch=='('){
                open++;
            }else{
                close++;
            }
            if(open>close){
                //invalid case
                open=0;
                close=0;
            }else if(open == close){
                maxlen= Math.max(maxlen,2 * open);
            }
        }
        return maxlen;
    }
}
}
