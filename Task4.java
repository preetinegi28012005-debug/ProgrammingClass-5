// find sum of all even digit in given no

class Task4{

    public static void main(String[] args) {
        int num = 284;
        int digit = 0;
        int sum = 0;

        while (num>0) {
            digit=num%10;
            if(digit%2==0){
                sum+=digit;
            }
            num=num/10;
        }
        System.out.println(sum);
    }
}