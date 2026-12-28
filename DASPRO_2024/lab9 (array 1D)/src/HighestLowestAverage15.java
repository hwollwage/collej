import java.util.Scanner;

public class HighestLowestAverage15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter how many array elements you want : ");
        int numberElements = sc.nextInt();
        
        int[] arrayList = new int[numberElements];
        int total = 0;

        System.out.println("Enter " + numberElements + " different numbers for comparing :");

        for (int i = 0; i < arrayList.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            arrayList[i] = sc.nextInt();
        }

        int lowest = arrayList[0];
        int highest = arrayList[0];

        for (int i = 0; i < arrayList.length; i++) {
            int num = arrayList[i];
            if (num > highest) {
                highest = num;
            }
            if (num < lowest) {
                lowest = num;
            }
            total += num;
        }
        
        double average = (double) total / numberElements;

        System.out.println("Highest value : "+highest);
        System.out.println("Lowest value : "+lowest);
        System.out.println("Average value : "+average);
        
        sc.close();
    }
}
