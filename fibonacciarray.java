import java.util.Scanner;

public class fibonacciarray  {
    public static void main(String args[]){
        int n,i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of fibonacci numbers to be displayed");
        n = sc.nextInt();
        int[] fib = new int[n];

        if (n>0) fib[0] = 0;
        if (n>1) fib[1] = 1;

        for(i=2;i<n;i++){
            fib[i] = fib[i-1] + fib[i-2];
        }

        System.out.println("Fibonacci Numbers:");
        
        int ccolumn = 0, crow = 1;
        int maxcol = 80, maxrow = 25;

        for(i=0;i<n;i++){
            String value = fib[i] + " ";

            if (ccolumn +value.length()> maxcol){
                System.out.println();
                crow++;
                ccolumn = 0;
            }

            if(crow > maxrow){
                break;
            }
            System.out.print(value);
            ccolumn = ccolumn + value.length();
            
        }
        System.out.println();
        sc.close();

    }
}