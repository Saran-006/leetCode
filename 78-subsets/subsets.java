class Solution {

    public static List<List<Integer>> res;

    public static void bt(int[] arr, int n,List<Integer> l){
        if(n>arr.length){
            return;
        }
        if (n==arr.length){
            res.add(new ArrayList<>(l));
        }
        else{
            l.add(arr[n]);
            bt(arr,n+1,l);
            l.remove(l.size()-1);
            bt(arr,n+1,l);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        res=new ArrayList<>();

        bt(nums,0,new ArrayList<Integer>());

        return res;
    }
}