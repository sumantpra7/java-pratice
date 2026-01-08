public class digitsum {
    public static void main(String[] args) {
        int sum=sum(90);
        System.out.println(sum);

    }
    static int sum(int n){
        if(n==0){
            return n;
        }else{
            return (n%10)+sum(n/10);
        }
    }
}
