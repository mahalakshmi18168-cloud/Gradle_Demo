import java.util.Scanner;

public class Gcd {
    static int Gcd1(int a, int b){
         int min=0;
        if(a>b){
            min=a;
        }else{
            min=b;
        }
        for(int i=min;i>=1;i--){
            if(a%i==0 && b%i==0){
            return i;
           
        }
       
    }
      return 1;   
}   

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
       System.out.println(Gcd1(a,b));
    
}
}
