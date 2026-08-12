import java.util.Scanner;

class main{
    static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter Number: ");
        int n = input.nextInt();

        int i = 0;
        while(i < 10){
            int k = 1;
            while(k <= 10-i){
                System.out.print(" ");
                k++;
            }
            int j = 0;
            while(j<= i*2){
                System.out.print("*");
                
                j++;
            }
            System.out.println();
            
            i++;
        }



    }
}