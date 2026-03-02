class StudentEx3{
private int rollno;
private String name;
StudentEx3(){
this.rollno = 1;
this.name = "Bhargavi";
}
StudentEx3(int rollno,String name){
this.rollno = rollno;
this.name = name;
}
void setRollno(int rollno){
this.rollno = rollno;
}
void setName(String name){
this.name = name;
}
int getRollno(){
return this.rollno;
}
String getName(){
return this.name;
}
}
class StudentEx4{
public static void main(String[] args){
StudentEx3 s1 = new StudentEx3();
StudentEx3 s2 = new StudentEx3(1,"Bhargavi");
System.out.println("Using getters");
System.out.println(s2.getRollno()+""+s2.getName());
s1.setRollno(1);
s1.setName("Bhargavi");
System.out.println("After using settters");
System.out.println(s1.getRollno()+""+s2.getName());
}
}
