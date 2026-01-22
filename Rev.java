public class Rev {
    public static void main(String[] args) {
        int n=11234;
        int rev=0;
        int temp=n;
        while(temp>0){
            int d=temp%10;
            rev=rev*10+d;
            temp=temp/10;
        }
        System.out.println("reverse number is:"+rev);
    }
}
