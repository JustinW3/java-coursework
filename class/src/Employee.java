public class Employee {
    public double pay;

    public String name;

    public String id;

    public String title;

    public int efficiency;
    public int pay;

    public void Employee(double pay, String name, String title, int efficiency) {
        this.pay = pay;
        this.id = id;
        this.title = title;
        this.efficiency = efficiency;
        this.name = name;

    }
 public void Display(){
     System.out.println("Name: " + name);

     System.out.println("Id: " + id);

     System.out.println("Title: " + title);

     System.out.println("Efficiency: " + efficiency);

     System.out.println("Pay: " + pay);


 }
 public void setName(String n){
     name = n;

 }
    public String getName(){
        return name;

    }
}