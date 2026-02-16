// find the  product of all digit in given no.

public class Task2 {
    
    public static void main(String[] args) {
        int num = 605;
        int digit = 0;
        int pro = 1;

        while (num>0) {
            digit = num%10;
            pro*=digit;
            num=num/10;
        }

        System.out.println(pro);
    }

}
