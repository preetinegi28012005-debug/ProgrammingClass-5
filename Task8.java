// check whether no start with 5 or 3

public class Task8 {

    public static void main(String[] args) {

        int num = 54231;

        // find first digit
        while (num >= 10) {
            num = num / 10;
        }

        if (num == 5 || num == 3) {
            System.out.println("Number starts with 5 or 3");
        } else {
            System.out.println("Number does NOT start with 5 or 3");
        }
    }
}
