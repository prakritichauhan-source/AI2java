package week3;

/**
 * Write a description of class DataTypeExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeExample
{ 
    public static void main(String[]arg)
    {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.BYTES);
        System.out.println(Integer.SIZE);
        
        System.out.println(Float.MAX_VALUE+ "\n"+Float.MIN_VALUE+ "\n" +Float.BYTES+ "\n"+Float.SIZE);
        
        System.out.println("My name is \"Prakriti\" ");
        
        byte b=12;
        byte d=13;
        byte e=(byte)(b+d);
        float f=233.3f;
        long l=200l;
        int a=20;
        float g=2.33f;
        double h=2.334;
        int x=(int)(a+g+h);
        System.out.println (x);
        char c= 'A';
        
        System.out.println((int)c);
        
        int p=50;
        System.out.println((char)p);
        
        int length=10;
        int breadth=20;
        int area=(length*breadth);
        System.out.println("Area" + area);
        
        int perimeter=(2*(length+breadth));
        System.out.println("Perimeter" + perimeter);
        
        int principal=500;
        int time=2;
        float rate=2.4f;
        
        float SI=((principal*time*rate)/100);
        System.out.println("SI" + SI);
        
        double CI=(principal * Math.pow((1+rate/100),time))-principal;
        
        System.out.println("CI" + CI);
    

    
    }
}

    // instance variables - replace the example below with your own