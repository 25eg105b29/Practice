import java.util.*;

public class Railway {
  String name;
  String id;
  Railway(String name, String id){
    this.name=name;
    this.id=id;
  }
  public String getname(){return name;};
  public String getid(){return id;};
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      ArrayList<Railway> passengers = new ArrayList<>();
      boolean isComplete=false;
      while(!isComplete){
       System.out.println("Enter the name of passenger:"+" ");
       String name=sc.nextLine();
       System.out.println("Enter the id of the passenger:"+" ");
       String id=sc.nextLine();
       passengers.add(new Railway(name,id));
       System.out.println("Do u wanna stop? 1.yes 2.no");
       int op=sc.nextInt();
       sc.nextLine();
       if(op==1){
        isComplete=true;
       }else{
        continue;
       }
      }
    
    for(Railway p: passengers){
      System.out.println("Name: "+p.getname()+", ID: "+p.getid());
    }

    while(true){
       System.out.println("Do u wanna cancel a ticket? 1.yes 2.no");
       int op=sc.nextInt();
       sc.nextLine();
       if(op==2){
        break;
       }
       Railway cancelled=passengers.remove(0);
       System.out.println(cancelled.getname()+"/"+cancelled.getid()+" reservation has been cancelled successfully!");
    }

    for(Railway p: passengers){
      System.out.println("Name: "+p.getname()+", ID: "+p.getid());
    }
}
}
