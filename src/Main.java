import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        double temp;
        double newTemp;
        String unit;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the temparature: ");
        temp = scanner.nextDouble();

        System.out.print("You want to convert celsius(C) or fahrenheit(F)?: ");
        unit=scanner.next().toUpperCase();

        newTemp = (unit.equals("C")) ? (temp-32) * 5/9 : (temp * 9/5)+32;

        System.out.printf("New temparature is %.1f %s" ,newTemp,unit);

        scanner.close();
    }
}