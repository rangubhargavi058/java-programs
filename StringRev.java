import java.util.Scanner;
class StringRev{
public static void main(String[] args){
StringRev obj=new StringRev();
obj.StringRev();
}
void StringRev(){
String str = new String("Bhargavi");
String temp = new String("");
int i =str.length()-1;
while(i>=0){
temp = temp+str.charAt(i);
i--;
}
System.out.println("Actual:" +str);
System.out.println("Reverse:" +temp);
}
}