import java.util.Scanner;
public class WaterLevelMonitor extends Workshop255
{ public static void main (String[]arg0){
Scanner sc = new Scanner(System.in);

System.out.println("Enter the Water Level in Liter");
int Waterlevel = sc.nextInt();
String Message =(Waterlevel> 1000)? "Warning:Waterlevel has reached 1000L or more!":"Normal";
System.out.println("Water level status is" + Message);
}



}