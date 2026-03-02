class StudentEx2{
private int rollno;
private String name;
StudentEx2(){
this.rollno = 1;
this.name = "Bhargavi";
}
StudentEx2(int rollno,String name){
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
public static void main(String[] args){
StudentEx2 s1 = new StudentEx2();
StudentEx2 s2 = new StudentEx2(1,"Bhargavi");
System.out.println("Object-1 Direct access\n"+s1.rollno+""+s2.name);
System.out.println("Using getters");
System.out.println(s1.getRollno()+""+s2.getName());
s1.setRollno(1);
s1.setName("Bhargavi");
System.out.println("After using settters");
System.out.println(s1.getRollno()+""+s2.getName());
}
}
