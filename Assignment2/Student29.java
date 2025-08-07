public class Student29{

int roll;
int marks;
String name;

public Student29(int roll, int marks, String name){
this.roll=roll;
this.marks=marks;
this.name=name;
}


public void display(){
System.out.println("roll: " + roll + " marks: "+marks + "name: " + name);
}

public static void main(String args[]){

Student29 s1 = new Student29(28,100,"Pranav");

s1.display();
}
}

