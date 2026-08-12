import java.util.Scanner;
public class pattern {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = input.nextInt();
    
        int i = 1;
        while(i <= n){
            int k = 0;
            while(k <= i){
                System.out.print(" ");
                k++;
            }
            int j = n;
            while(j >= (2*i)-1){
                System.out.print("*");
                j--;
            }
            System.out.println();
            i++;
        }

    }
}
