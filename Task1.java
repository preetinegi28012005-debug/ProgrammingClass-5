// find sum of all digit in given number

public class Task1 {
    
    public static void main(String[] args) {
        int num = 800;
        int digit = 0;
        int sum = 0;

        while (num>0) {
            digit = num%10;
            sum+=digit;
            num=num/10;
        }

        System.out.println(sum);
    }


}
