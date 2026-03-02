import java.util.Scanner;
class StringRev1{
public static void main(String[] args){
StringRev1 obj=new StringRev1();
obj.StringRev();
}
void StringRev(){
Scanner scan = new Scanner(System.in);
String str=scan.next();
String temp=new String("");
int i=str.length()-1;
while(i>=0){
temp=temp+str.charAt(i);
i--;
}
System.out.println("Actual:" +str);
System.out.println("Reverse:" +temp);
}
}
