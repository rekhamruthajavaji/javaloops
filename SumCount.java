import java.util.*;
public class SumCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter any digit:");
        int n=sc.nextInt();
        int sum=0;
        int count=0;
        int temp=n;
        while(temp>0){
            int d=temp%10;
            sum=sum+d;
            count++;
            temp=temp/10;
        }
        System.out.println("sum of the digit:"+sum);
        System.out.println("count of digits:"+count);

    }
}
