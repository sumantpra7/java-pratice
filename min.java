public class min {
    public static void main(String[] args) {
        int[] arr={14,390,23,11,90};
        System.out.println(mon(arr));
    }
    static int mon(int[] arr){
        int ans = arr[0];
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]<ans){
                ans=arr[i];
            }
        }
        return ans;
    }
}
