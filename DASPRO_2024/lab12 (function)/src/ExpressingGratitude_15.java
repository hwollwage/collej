import java.util.Scanner;

public class ExpressingGratitude_15 {

    public static String getGreetingRecipient() {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the name of the people you want to greet : ");
        String recipientName = input.nextLine();
        input.close();
        return recipientName;
    }

    public static void sayThankyou() {
        String name = getGreetingRecipient();
        System.out.println("Thank you "+name+" for being the best teacher in the world.\n"+
        "You inspireed in me a love for learning and made me feel like i could ask you anything");

        String additionalGreeting = "I hope you well";
        sayAdditionalGreetings(additionalGreeting);
    }

    public static void sayAdditionalGreetings(String greeting) {
        System.out.println(greeting);
    }

    public static void main(String[] args) {
        sayThankyou();
    }
}
