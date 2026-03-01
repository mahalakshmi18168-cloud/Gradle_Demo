class Human
{
    private int age;
    private String name;

public String getName(){
    return name;
}
public int getAge(){
    return age;
}
public void setAge(int age){
    this.age=age;
}
public void setName(String name){
    this.name=name;
}
}

public class Main
{
    public static void main(String[] args)
    {
       Human obj=new Human();
       obj.setAge(12);
       obj.setName("maha");
       System.out.println(obj.getAge()+ ":" + obj.getName());
    }
}