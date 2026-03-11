import java.util.Random;

public class EvenOrOdd {
    public static void main(String[] args) {
        Random random = new Random();
        int randomNumber = random.nextInt(100) + 1;
        System.out.println("Random number generated: " + randomNumber);
        if (randomNumber % 2 == 0) {
            System.out.println("The number " + randomNumber + " is Even.");
        } else {
            System.out.println("The number " + randomNumber + " is NotEven.");
        }
    }
}