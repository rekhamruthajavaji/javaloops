public class Palindrome {
    public static void main(String[] args) {
        int n=11;
        int rev=0;
        int temp=n;
        while(temp>0){
            int d=temp%10;
            rev=rev*10+d;
            temp=temp/10;
        }
        if(n==rev){
            System.out.println(n+" is palindrome");
        }
        else{
            System.out.println(n +" is not palindrome");
        }
    }
}
