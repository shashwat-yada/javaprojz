
import java.util.Random;
import java.util.Scanner;

class project{
    public static void main(String[] args) {
        Random rando=new Random();
        int num=rando.nextInt(100)+1;

        //System.out.println("random num:"+num);

        int attempt=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the input num:");
        int guess=sc.nextInt();
        

        while(attempt++<11){
            if(guess==num){
                System.out.println("coreect guess");
                break;
                
            }
            else if(guess>num){
                System.out.println("too high");
                

            }
            else{
                System.out.println("too low");
                
            }
          
            System.out.println("another guess: ");
            guess=sc.nextInt();
        


        }
        if(attempt>10){
            System.out.println("Game over!!");
        }
        else{
            System.out.println("end game");
        }





        
        
    }

}