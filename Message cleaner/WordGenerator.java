import java.util.*;

public class wordGenerator {
    public static void main(String[] args) {
      String result=" ";
      Scanner sc = new Scanner(System.in);
      String str=sc.nextLine();
      System.out.println("Original string: "+str);
      for(char s: str.toCharArray()){
        if((s>='a' && s<='z') || (s>='A' && s<='Z')){
          result=result+s;
        }
        else{
          continue;
        }
      }
      System.out.println("Updated string:"+result);

    }
}
