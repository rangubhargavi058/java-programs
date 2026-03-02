public class Student3{
public int vtuno;
public String name;
public String dept;

public static void main(String[] args){

Student3 obj1 = new Student3();
obj1.display();
}
Student3(){
vtuno=25203;
name="Jaya";
dept="CSE";
}
void display(){
System.out.println(vtuno+" "+name+" "+dept);
}
}
