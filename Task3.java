// find sum of factorial of all digit in given no.

public class Task3 {
    
    public static void main(String[] args) {
        int num = 321;  // 6+2+1
        int digit = 0;
        int sum = 0;


        while (num>0) {
            digit=num%10;

            int fact = 1;
            
            for(int i=1; i<=digit; i++){
                fact=fact*i;
            }
            

            sum +=fact;
            num=num/10;

        }

        System.out.println(sum);
    }
}

