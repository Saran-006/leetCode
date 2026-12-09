class Solution {

    public static boolean isValid(String s){
        Stack<String> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            String x=s.substring(i,i+1);
            if (x.equals("(")){
                stack.push("(");
            }
            else{
                if (stack.size()>0 && stack.peek().equals("(")){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
        }
        return (stack.size()==0)?true:false;
    }

    public int longestValidParentheses(String s) {

        System.out.println(isValid("()(((())))"));
        
        int open=0;
        int close=0;
        String current="";
        int best=0;

        for(int i=0;i<s.length();i++){
            if (s.substring(i,i+1).equals("(")){
                open++;
            }
            else{close++;}

            if(open>=close){
                current+=s.substring(i,i+1);
            }
            if(open<close || i==s.length()-1){
                System.out.println(".");
                if (isValid(current)){
                    best=Math.max(best,current.length());
                }
                open=0;
                close=0;
                // current=s.substring(i,i+1);
                current="";
            }
            // System.out.println(current+" "+open+" "+close);
        }
        open=0;
        close=0;
        current="";
        for(int i=s.length()-1;i>=0;i--){
            if (s.substring(i,i+1).equals(")")){
                open++;
            }
            else{close++;}

            if(open>=close){
                current=s.substring(i,i+1)+current;
            }
            if (current.length()>best && open>0 && open==close && isValid(current)){
                best=Math.max(best,current.length());
            }
            if(open<close || i==0){
                System.out.println("."+current);
                if (current.length()>best && isValid(current)){
                    best=Math.max(best,current.length());
                }
                open=0;
                close=0;
                // current=s.substring(i,i+1);
                current="";
            }
            // System.out.println(current+" "+open+" "+close);
        }

        return best;
    }
}