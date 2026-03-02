class StudentEx1{
private int date_of_birth;
private int roll_no;
StudentEx1() {
this.date_of_birth = 16032005;
this.roll_no = 1;
}
StudentEx1(int date_of_birth, int roll_no) {
this.date_of_birth = date_of_birth;
this.roll_no = roll_no;
}
void setDateOfBirth(int date_of_birth) {
this.date_of_birth = date_of_birth;
}
void setRollNo(int roll_no) {
this.roll_no = roll_no;
}
int getDateOfBirth() {
return this.date_of_birth;
}
int getRollNo() {
return this.roll_no;
}
void display() {
System.out.println("Date of Birth: " + date_of_birth);
System.out.println("Roll No: " + roll_no);
}
public static void main(String[] args) {
StudentEx1 obj1 = new StudentEx1(16032005, 1);
obj1.display();
}
}

