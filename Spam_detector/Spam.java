import java.util.*;

public class Spam {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      String msg=sc.nextLine();
      msg=msg.toLowerCase();
      String[] spamkeywords={"free", "winner", "prize", "cash", "bonus", "claim", 
    "100%", "guarantee", "crypto", "investment", "earn money", 
    "risk-free", "discount", "credit card", "wire transfer",
    "urgent", "act now", "limited time", "expires", 
    "immediately", "last chance", "offer expires", "don't miss",
    "click here", "subscribe", "buy now", "order now", 
    "unsubscribe", "visit our website", "sign up now", "apply now",
    "verify your account", "suspended", "password", 
    "login", "security alert", "account blocked", "confirm your identity"};

    boolean isSpam=false;
    for(String keyword: spamKeywords){
      if(msg.contains(keyword)){
        isSpam=true;
        break;
      }
    }
    System.out.println(isSpam?"Spam Message":"Not Spam");
    }
}
