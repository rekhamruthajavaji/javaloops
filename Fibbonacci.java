import java.util.*;

public class Fibbonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("wenter n value:");
        int n=sc.nextInt();
        int a=0;
        int b=1;
        System.out.println("fibonacci series upto "+n+"terms:");
        for(int i=1;i<=n;i++){
            System.out.println(a+" ");
            int next=a+b;
            a=b;
            b=next;
        }
        
       }
}
 
