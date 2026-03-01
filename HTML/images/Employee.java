class NewEmployee
{
   String name;
   float salary;
   int usn;
public NewEmployee(String s,double f,int i){
       name=s;
       salary=(float) f;
       usn=i;
   }

void display(){
    // System.out.println(name);  //using reference variable
    // System.out.println(salary);
    // System.out.println(usn);
    System.out.println(name+ ":" +salary+ ":" +usn);
}

}
public class Employee {
    public static void main(String[] args){
    NewEmployee a1=new NewEmployee("nmama",20300.0,678);
    //  a1.name="mmmm";
    //  a1.salary=100000;
    //  a1.usn=345;
    //  a1.display();
    // a1.getValues("maha", 10000, 345);
    a1.display();
    }
    
}
