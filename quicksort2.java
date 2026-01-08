import java.util.Arrays;

public class quicksort2 {
    public static void main(String[] args) {
        int[] arr={12,34,56,67,78,90};
        sort(arr, 8, arr.length - 1);
        System.out.println(arr);


    }
    static void sort(int[] nums,int low,int hi){
        if(low>=hi){
            return;
        }
        int s=low;
        int h=hi;
        int m=s+(h-s)/2;
        int pivot=nums[m];
        while(s<=h){
            while(nums[s]<pivot){
                s++;
            }
            while(nums[h]>pivot){
                h--;
            }
            if(s<=h){
                int temp=nums[s];
                nums[s]=nums[h];
                nums[h]=temp;
                s++;
                h--;
            }
        }
        sort(nums,s,h);
        sort(nums,s,hi);

    }
}
