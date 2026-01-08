public class paledrome {
    public static void main(String[] args) {
        int num=8568;
        int rev=0;
        int org=num;
        while(num!=0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        if(org==rev){
            System.out.println("palendronome");
        }else{
            System.out.println("not a palendrome");
        }
    }
}
