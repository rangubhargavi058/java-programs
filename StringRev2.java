import java.util.Scanner;
class StringRev2{
public static void main(String[] arg){
StringRev2 obj=new StringRev2();
obj.StringRev();
}
void StringRev(){
Scanner scan=new Scanner(System.in);
String str=scan.nextLine();
String temp = new String("");
int i=str.length()-1;
while(i>=0){
temp=temp+str.charAt(i);
i--;
}
System.out.println("Actual:" +str);
System.out.println("Reverse:" +temp);
}
}

