class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        long l=0;
        int m=0;
        long cd=(long)Integer.MAX_VALUE;
        long r=0;for(int i=0;i<nums.length;i++){r+=nums[i];}
        

        for(int i=0;i<nums.length;i++){
            r-=nums[i];
            l+=nums[i];

            long lm=l/(long)(i+1);
            long den=(long)(nums.length-i-1);
            long rm=(den>0)?r/den:0;


            long diff=Math.abs(lm-rm);

            if(diff<cd){
                System.out.println("l:"+l+" r:"+r+" diff:"+diff+" cd:"+cd+" i:"+i);
                cd=diff;m=i;}

        }
        System.gc();

        return m;
    }
}