import java.util.Scanner;
public class Practice4number15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angle1,angle2,angle3;

        System.out.print("Enter The First Angle : ");
        angle1 = sc.nextInt();

        System.out.print("Enter The Second Angle : ");
        angle2 = sc.nextInt();

        System.out.print("Enter The Third Angle : ");
        angle3 = sc.nextInt();

        if ((angle1 + angle2 + angle3 == 180) && (angle1 > 0 && angle2 > 0 && angle3 > 0)) {
          // requirement segitiga  
        
            if (angle1 == angle2 && angle2 == angle3) {
                System.out.println("This Is Equilateral Triangle");
            } else if (angle1 == 90 || angle2 == 90 || angle3 == 90) {
                System.out.println("This Is Right Angle Triangle ");
            } else if (angle1 > 90 || angle2 > 90 || angle3 > 90) {
                System.out.println("This is Obtuse Triangle");
            } else {
                System.out.println("This Is Acute Triangle");
            } 
        } else {
            System.out.println("Invalid, That's Not Triangle");
        }  sc.close();     
    }
}