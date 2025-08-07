public class ConstructorCopy {

int Emp_id ;

String name;


 public ConstructorCopy (int id ,String n )
{
Emp_id=id;
name=n;
System.out.println("Roll no :-"+Emp_id  + "Name of student :-"+ name);

}
 public ConstructorCopy (ConstructorCopy obj ){
Emp_id = obj.Emp_id;
name=obj.name;
System.out.println("Roll no :-"+Emp_id  + "Name of student :-"+ name);
}


public static void main(String[] args){

ConstructorCopy e = new ConstructorCopy(28,"Pranav");
ConstructorCopy e2 = new ConstructorCopy (e);


}
}