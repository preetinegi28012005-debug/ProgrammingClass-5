// check whether zero present in no. or not (Duck no.)

public class Task5 {
    
    public static void main(String[] args) {
        int num = 23899;
        int digit = 0;
        boolean isDuck=false;

        while (num>0) {
        digit = num%10;
        if(digit==0){
            isDuck=true;
            break;
        }
        num=num/10;
        }
        
        if(isDuck){
            System.out.println("Duck no.");
        }
        else{
            System.out.println("No Duck no.");
        }
    }
}
