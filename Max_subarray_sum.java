//kadens algorithm
//[-1,2,3,-4,7,6]
//answer:-14
class Max_subarray_sum{
    public static int maxsubarraysum(int []arr){
        int curr_sum=arr[0];
        int max_sum=arr[0];
        for(int i=1;i<arr.length;i++){
            curr_sum=Math.max(arr[i],curr_sum+arr[i]);
            max_sum=Math.max(max_sum,curr_sum);
        }
        return max_sum;
    }
    public static void main(String[] args){
        int[] arr={-1,-2,4,-6,5};
      System.out.print(maxsubarraysum(arr));
        
    }
}