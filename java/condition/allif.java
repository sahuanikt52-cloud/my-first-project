package condition ;

import java.util.Scanner;



public class allif {
    public static void ain(String[]args){

        // else if statement

          Scanner sc= new Scanner(System.in);
          int a = sc.nextInt();

        if(a < 18){
            System.out.println("not adult");
        }else if(a<60){
            System.out.println("adult");
        }else{
            System.out.println("old man");
        }

    }
}