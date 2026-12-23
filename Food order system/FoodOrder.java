class FoodOrder{
  private int quantity;
  private String food;
  private int price;
  private String status="Pending";

  FoodOrder(String food, int quantity, int price){
    if(quantity<=0 || price<=0){
      System.out.println("Invalid price or quantity");
      return;
      }
    this.quantity=quantity;
    this.food=food;
    this.price=price;
    status="Confirm";
  }
  
  public void setQuantity(int q){
    if(quantity>0){
      quantity=quantity+q;
    }
    else{
      System.out.println("Invalid quantity");
    }
  }

  public void confirmOrder(){
    if(status.equals("Pending")){
      System.out.println("Order is pending");
    }
    else{
      System.out.println("Order is confirmed!");
    }
  }

  public int totalPrice(){
    return price*quantity;
  }

  public void display(){
    System.out.println("Quantity: "+quantity);
    System.out.println("Food: "+food);
    System.out.println("Price: "+price);
    System.out.println("Status: "+status);
  }
}


class Main{
  public static void main(String[] args){
    FoodOrder f = new FoodOrder("Idli",5,-120);
    f.setQuantity(-2);
    f.confirmOrder();
    System.out.println("Total price = "+f.totalPrice());
    f.display();
    System.out.println("\n----------------------------------------------\n");
     FoodOrder f1= new FoodOrder("dosa",2,100);
    f1.setQuantity(3);
    f1.confirmOrder();
    System.out.println("Total price = "+f1.totalPrice());
    f1.display();
  }
}
