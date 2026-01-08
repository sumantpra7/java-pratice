public class Rbs {
    public static void main(String[] args) {
        int[] arr={5,6,7,8,9,1,2,3,4,5,6,7};
        System.out.println(search(arr,9,0,arr.length-1));

    }
    static int search(int[] arr,int target,int f, int l) {
        if (f > l) {
            return -1;
        }
        int m=f+(l-f)/2;
        if (arr[m]==target){
            return m;
        }
        if(arr[f]<=arr[l]){
            if(target >= arr[f]&&target<=arr[m]){
                return search(arr,target,f,m-1);
            }else{
                return search(arr,target,m+1,f);
            }
        }
        if(target>=arr[m]&&target<=arr[l]){
            return search(arr,target,m+1,l);
        }
        return search(arr,target,f,m-1);
//code has error a logical error not fixed till 11-11-25 20:26 ist

    }
}
