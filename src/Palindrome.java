import java.util.Scanner;

public class Palindrome {
    public  static String reverse(String str){
        String reversed="";
        for(int i=str.length()-1;i>=0;i--){
            reversed+=str.charAt(i);
        }
        if(str.equalsIgnoreCase(reversed)){
            return reversed.toLowerCase() + "  is Palindrome.";
        }
        else{
            return str +"  is not Palindrome.";
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String ourString = input.nextLine();
        String reversedString = reverse(ourString);
        System.out.println(reversedString);
    }
}