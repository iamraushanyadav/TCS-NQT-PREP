import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int a=0;
        int b=1;
        int count=0;
        for(int i=1;i<=num;i++){
           // System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
            count++;
        }
        System.out.println(count);
        
    }
}

    

