import java.util.Scanner;

public class Bank15 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int init_sav_amount, sav_peroid;
        double final_sav_amount, interest, interest_percent = 0.02;

        System.out.println("Input your initial savings amount: ");
        init_sav_amount = sc.nextInt();
        System.out.println("Input your savings peroid: ");
        sav_peroid = sc.nextInt();

        interest = sav_peroid * interest_percent * init_sav_amount;
        final_sav_amount = interest + init_sav_amount;

        System.out.println("Interest" + interest);
        System.out.println("Final savings amout: " + final_sav_amount);

        sc.close();
    }
}