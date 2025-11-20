

public class Math_Operations
{
import java.util.Scanner;


{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the grade");
        int studentgrade = sc.nextInt();
        String Result =(studentgrade>= 40)?"Pass":"Fail";
        System.out.println("The student has" + Result);
        
        }
    }
    