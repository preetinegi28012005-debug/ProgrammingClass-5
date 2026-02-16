// check whether end with odd digit or even digit

public class Task7 {

    public static void main(String[] args) {
    int num=9871;

    int digit=num%10;

    if(digit%2==0){
        System.out.println("Even");
    }
    else{
        System.out.println("odd");
    }
    }
    
}
