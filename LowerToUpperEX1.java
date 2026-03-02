import java.util.Scanner;
class LowerToUpperEX1 {
public static void main(String[] args) {
LowerToUpperEX obj = new LowerToUpperEX();
obj.convertToUpper();
}
void convertToUpper() {
String str = "Bhargvai";
String temp = str.toUpperCase();
System.out.println("Original String:" +str);
System.out.println("Converted String:" +temp);
}
}
