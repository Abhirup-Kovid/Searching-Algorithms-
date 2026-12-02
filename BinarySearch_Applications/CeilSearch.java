package BinarySearch_Applications;

public class CeilSearch {
    public static int ceilSearch(int[] arr, int target){
        int low = 0;
        int high = arr.length-1;
        int ans=-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid] >= target){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return arr[ans];
    }

    public static void main(String[] args) {
        int[] arr = {1,3,5,7,9};
        int target = 6;

        int res = ceilSearch(arr, target);
        System.out.println("The ceil of: "+target+" in the array is: "+res);
    }
}
