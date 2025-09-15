import java.util.Scanner;

public class SimpleCalculator{
    public static double add(double a,double b){
        return a+b;
    }
    public static double sub(double a,double b){
        return a-b;
    }
    public static double mul(double a,double b){
        return a*b;
    }
    public static double div(double a,double b){
        if(b==0){
            return 0.0;
        }
        return a/b;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        boolean continuing=true;
        while(continuing){
            System.out.println("Enter the first number:");
            double num1= input.nextDouble();
            System.out.println("Enter the second number:");
            double num2= input.nextDouble();

            System.out.println(num1+"+"+num2+"=" +add(num1,num2));
            System.out.println(num1+"-"+num2+"=" +sub(num1,num2));
            System.out.println(num1+"*"+num2+"=" +mul(num1,num2));
            System.out.println(num1+"/"+num2+"=" +div(num1,num2));

            System.out.println("do want to calculate  other numbers? y/n" );
            String answer =input.next();
            if(answer.equalsIgnoreCase("n")){
                continuing=false;

            }

            System.out.println();

        }
        input.close();

    }

}
