public class Student{

String name;
int id ;
int salary;
double cgpa;

public Student(){
name="Default name";
id=0;
salary=0;
System.out.println(" name= "+ name + " id= "+ id +  " salary = " + salary);
}

public Student(String name, int id ){

this.name=name;
this.id=id;

System.out.println("name="+name+ "id="+id );
}



public Student(String name, int id, int salary){

this.name=name;
this.id=id;
this.salary=salary;

System.out.println("name = " +name+ " id = " +id+  " salary= "+ salary);
} 

public Student(String name, int id, int salary,double cgpa){

this.name=name;
this.id=id;
this.salary=salary;
this.cgpa=cgpa;


System.out.println("name= "+ name+ "id= " +id+  "salary= "+salary+ "cgpa= "+cgpa);
}


	public static void main(String[]args){

  Student s = new Student();
  Student s1 = new Student("pranav",28);
  Student s2 = new Student("pranav",28,1000);
  Student s3 = new Student("pranav",28,2000,8.5);

}
}