import java.util.Scanner;

public class FindNumberCondition {
    public static void main(String[] args) {
        // write a program find the negative and positive number, 
       Scanner sc =new Scanner (System.in);
        System.out.print("Enter the First Number :");
        int num = sc.nextInt();
        if( num >0){
            System.out.print("This is a Positive Number ");
        }else if(num <0){
            System.out.print("This is a Negative Number ");
        } else {
            System.out.print("Give number is 0");
        }
    }
}
