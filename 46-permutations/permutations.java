class Solution {

    public static boolean[] v;
    
    public static List<List<Integer>> r;

    public static void bt(int[] nums,ArrayList<Integer> l,int n){

        if (n>=nums.length){
            r.add(new ArrayList<>(l));
            return;
        }


        for(int i=0;i<nums.length;i++){
            if (!v[i]){
                v[i]=true;
                l.add(nums[i]);
                bt(nums,l,n+1);
                l.remove(l.size()-1);
                v[i]=false;
            }
        }


    }
     
    public List<List<Integer>> permute(int[] nums) {
        v=new boolean[nums.length];

        r=new ArrayList<>();

        bt(nums,new ArrayList<Integer>(),0);

        return r;
    }
}