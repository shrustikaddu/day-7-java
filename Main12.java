import java.util.Scanner;
public class Main12{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int GCD =1;
        for (int i =1;i<=a && i<=b;i++){
            if (a%i==0 && b%i==0){
                GCD = i;
            }
        }
        System.out.println("GCD of " + a + " and " + b + " is: " + GCD);
    }
}