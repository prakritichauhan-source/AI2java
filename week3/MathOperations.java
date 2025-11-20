package week3;

import java.util.Scanner;

public class MathOperations
{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the grade");
        int studentgrade = sc.nextInt();
        String Result =(studentgrade>= 40)?"Pass":"Fail";
        System.out.println("The student has" + Result);
        
        }
    }
    