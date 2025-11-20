import java.util.Scanner;
public class Workshop255
{ public static void main(String[] arg) {
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter First Number");
    int FirstNumber = sc.nextInt();
    
    System.out.println("Enter Second Number");
    int SecondNumber = sc.nextInt();
    
    int sum=FirstNumber+SecondNumber;
    System.out.println("The sum is" + sum);
    
    int sub=FirstNumber-SecondNumber;
    System.out.println("The value after substraction is" + sub);
    
    int multi=FirstNumber*SecondNumber;
    System.out.println("The value after multiplication is" + multi);
    
    float div=(float)FirstNumber/SecondNumber;
    System.out.println("The value after division is" + div);
    
    int bigger = (FirstNumber > SecondNumber) ? FirstNumber : SecondNumber;
    System.out.println("GreaterNumber is" + bigger);
    
    sc.close();

    
}
}