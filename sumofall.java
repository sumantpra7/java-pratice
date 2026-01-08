public class sumofall {
    public static void main(String[] args) {
        int ans=prod(12);
        System.out.println(ans);

    }
    static int prod(int n){
        if(n%10==n){
            return n;
        }
        return (n%10 )+prod(n/10);
    }
}
