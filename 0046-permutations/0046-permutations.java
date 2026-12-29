class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        backtrack(nums,0,res);
        return res;
    }
    public void backtrack(int a[],int k,List<List<Integer>> res){
        if(k==a.length){
            List<Integer> c=new ArrayList<>();
            for(int n:a){
                c.add(n);
            }
            res.add(c);
            return;
        }
        for(int i=k;i<a.length;i++){
            swap(a,k,i);
            backtrack(a,k+1,res);
            swap(a,k,i);
        }
    }
    public void swap(int a[],int i,int j){
        int t=a[i];
        a[i]=a[j];
        a[j]=t;
    }
}