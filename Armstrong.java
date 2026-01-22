public class Armstrong {
    public static void main(String[] args) {
        int n=9546;
        int sum=0;
        int temp=n;
        while(temp>0){
            int d=temp%10;
            sum=sum+d*d*d;
            temp=temp/10;
        }
        if(sum==n){
            System.out.println("armstrong");
        }
        else{
            System.out.println("not armstrong number");
        }
    }
}
