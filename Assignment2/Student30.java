public class Student30{

int a,b;

public Student30(){
this(10,20);
System.out.println("no argument constructor");
}

public Student30(int a, int b){
int c = a+b;
System.out.println( "Addition is: "+ c);
}

public static void main(String args[]){
Student30 s1 = new Student30();
}
}