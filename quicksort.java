import java.util.Arrays;

public class quicksort {
    public static void main(String[] args) {
        int[] arr={4,5,6,7,83,12,76,};
       arr= Arrays.stream(arr).sorted().toArray();
        System.out.println(Arrays.toString(arr));
    }
}
