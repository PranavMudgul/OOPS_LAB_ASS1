public class Constructor {

int id ;
int salary;
String name;


 public Constructor()
{
id = 28;
name = "Pranav";
salary=25000;

}


public static void main(String[] args){

Constructor e = new Constructor();

System.out.print("Information");

System.out.println("Name of student :-"+e.name);
System.out.println("Roll no :-"+e.id);
System.out.println("Salary :- "+e.salary);


}
}