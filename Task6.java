// no. start with even or odd digit

public class Task6 {

    public static void main(String[] args) {

        int num = 23890;

        while (num >= 10) {
            num = num / 10;
        }

        if (num % 2 == 0) {
            System.out.println("Starts with Even digit");
        } else {
            System.out.println("Starts with Odd digit");
        }
    }
}
