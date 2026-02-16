class Palidrone{

    public static void main(String[] args) {
        int num = 87;
        int digit = 0;
        int rev = 0;
        int n1=num;

        
        while(num>0){
            digit = num%10;
            rev = rev*10+digit;
            num = num/10;
        }

        if(n1==rev){
            System.out.println("Palidrone");
        }

        else{
            System.out.println("not Palidrone");
        }


        
    }


}