import java.util.Scanner;
class Palindrome {
public static void main(String[] args) {
Palindrome obj = new Palindrome();
obj.String();
}
void String() {
Scanner scan = new Scanner(System.in);
System.out.print("Enter a string: ");
String str = scan.next();        
String temp = "";
int i = str.length() - 1;
while (i >= 0) {
temp = temp + str.charAt(i);            
i--;
 }
System.out.println("Actual: " + str);
System.out.println("Reverse: " + temp);
 if (str.equals(temp)) {
 System.out.println(str + " is a palindrome");
 } 
else {
System.out.println(str + " is not a palindrome");
}
scan.close();
}
}
