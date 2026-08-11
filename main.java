import java.util.Scanner;

class main{
    static void main(String[] args){

        // int i = 0;
        // while(i < 10){
        //     int j = 0;
        //     while(j<= i){
        //         System.out.print("*");
                
        //         j++;
        //     }
        //     System.out.println();
        //     i++;
        // }

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Number: ");
        int n = input.nextInt();

        for(int i = 1; i <= n; i++){
            for(int k = 0; k >= 1; k--){
                System.out.println(" ");
            }
            for(int j = 1; j <= n*2-i; j ++){
                System.out.print("*");
                System.out.println();
            }
        }


    }
}