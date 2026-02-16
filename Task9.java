// check whther no. contain 7 or divisible by 7  // buzz

public class Task9 {

    public static void main(String[] args) {

        int num = 12367899;

        if (num % 7 == 0 || num % 10 == 7) {
            System.out.println("Buzz Number");
        } else {
            System.out.println("Not a Buzz Number");
        }
    }
}
