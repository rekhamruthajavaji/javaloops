public class GCDLCM {
    public static void main(String[] args) {
        int a=36, b=0;
        int x=a, y=b;
        while(y!=0){
            int temp=y;
            y=x%y;
            x=temp;
        }
        int gcd=x;
        int lcm=(a*b)/gcd;
        System.out.println("gcd:"+gcd);
        System.out.println("lcm:"+lcm);
    }
}
