import java.util.*;


public class demo5 {
    public static void main(String[] args){
        System.out.println("***WELCOME TO WEIGHT CONVERTER***");
        System.out.println("case-1 : kg-gm");
        System.out.println("case-2 : gm-kg");
        Scanner s=new Scanner(System.in);
        System.out.println("enter your choice");
        int n=s.nextInt();
        //System.out.println("enter your ");

        switch(n){
            case 1: System.out.println("Enter your weight in kg");
            int w=s.nextInt();
            //float r=w*1000;
           float r=(float )w;
                 r=w*1000;
            System.out.println("the weight in gms is :"+r);
            break;

            case 2: System.out.println("Enter your weight in gm");
                float e=s.nextFloat();
               //float u=(float )e;
                float u=e/1000;
                System.out.println("the weight in kg is :"+u);
                break;
            default :
                System.out.println("***THANKYOU***");
                break;
        }


    }
}
