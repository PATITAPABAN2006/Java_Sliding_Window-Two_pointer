// Leecode 219.Contains_duplicates_II
import java.util.*;
class Contains_duplicates_II{
    public static boolean containsNearByDuplicates(int []nums,int k){
        HashSet<Integer> s=new HashSet<>();
        int l=0;
        int r=k;/*consider this input when arrray will be [1] , k=1 & [99,99] k=2,
        it will cause ArrayIndexOutOfBound error thats why keeping it min(k,nums.length-1) 
        is considered as safe which will consider k length maximum upto nums.length-1 not beyond that 
        */
       //Time complexity:O(N)
       //Space complexity:O(min(k,n))
        Space complexity(O(min(k,n)))

        for(int i=l;i<=k;i++){
            if(!s.contains(nums[i])){
                s.add(nums[i]);
            }
            else{
                return true;
            }
        }
        while(r < nums.length){
            s.remove(nums[l]);
            l++;
            r++;
            if(!s.contains(nums[r])){
                s.add(nums[r]);
            }
            else{
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int []nums={1};
        int k=1;
        System.out.print(containsNearByDuplicates(nums,k));

    }
}