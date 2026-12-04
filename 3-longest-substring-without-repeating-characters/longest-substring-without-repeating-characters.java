class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<String> cur=new HashSet<>();
        int n=s.length();
        int len=0;
        int start=0;
        for(int i=0;i<n;i++){
            // System.out.println(cur);
            if (cur.contains(s.substring(i,i+1))){
                len=Math.max(len,cur.size());
                for(int j=start;j<i;j++){
                    start+=1;
                    cur.remove(s.substring(j,j+1));  
                    if (!cur.contains(s.substring(i,i+1))){
                        break;
                    }
                }
                cur.add(s.substring(i,i+1));
            }
            else{
                cur.add(s.substring(i,i+1));
            }
        }
        len=Math.max(len,cur.size());
        return len;   
    }
}