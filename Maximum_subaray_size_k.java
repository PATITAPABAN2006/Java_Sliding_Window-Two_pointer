class Maximum_subarray_size_k{
    public static int subarraysum(int []nums,int k){
        int l=0;
        int r=k-1;
        int sum=0;
        int maxsum;
        for(int i=0;i<=r;i++){
            sum+=nums[i];
        }
        maxsum=sum;
        while(r<nums.length-1){
            sum=sum-nums[l];
            l++;
            r++;
            sum+=nums[r];
            maxsum=Math.max(maxsum,sum);   
        }

        return maxsum;   
    }
    public static void main(String[] args){

        int []arr={1,2,3,-5,5,4,3,2};
        System.out.println(subarraysum(arr,4));

    }
}