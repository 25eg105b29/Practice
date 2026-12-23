import java.util.*;

public class Prime_num {
  int num;
    Prime_num(int num){
    this.num=num;
    }
    void prime(){
      if(num<=1){
        System.out.println("The number "+num+" is not a prime number.");
      }
      else{
        boolean isPrime=true;
        for(int i=2;i<=num/i;i++){
          if(num%i==0){
            isPrime=false;
            break;
          }
        }
        if(isPrime){
          System.out.println("The number "+num+" is a prime number.");
        }
        else{
          System.out.println("The number "+num+" is not a prime number.");
        }
      }
    }
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      int n=sc.nextInt();
      int[] a= new int[n];
      for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
      }
      for(int i=0;i<n;i++){
        Prime_num p= new Prime_num(a[i]);
        p.prime();
      }
    }
}
