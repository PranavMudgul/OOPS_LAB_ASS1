public class Student28{

int roll;
int marks;
String name;

public Student28(int roll, int marks, String name){
roll=roll;
marks=marks;
name=name;
}


public void display(){
System.out.println("roll: "+roll +"marks: "+marks+"name: "+name);
}

public static void main(String args[]){

Student28 s1 = new Student28(28,100,"Pranav");

s1.display();
}
}

