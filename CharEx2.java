import java.util.Scanner;
class CharEx2 {
public static void main(String[] args) {
CharEx2 ce = new CharEx2();
ce.CharArray();
}
void CharArray() {
Scanner scan = new Scanner(System.in);
System.out.print("Enter a character: ");
char c = scan.next().charAt(0);
char nextChar = (char)(c + 1);
System.out.println("Entered character: " + c);
System.out.println("Next character: " + nextChar);
}
}
