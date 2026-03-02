import java.util.Scanner;
class PalindromeCaseInSensitive {
public static void main(String[] args) {
PalindromeCaseInSensitive obj = new PalindromeCaseInSensitive();
obj.palindrome();
}
void palindrome() {
Scanner scan = new Scanner(System.in);
String str = "Madam";        
String temp = "";
int i = str.length() - 1;
while (i >= 0) {
temp = temp + str.charAt(i);            
i--;
}
if (str.equals(temp)) {
System.out.println("palindrome(CaseInSensitive)");
} 
else {
System.out.println("not a palindrome(CaseInSensitive)");
}
}
}
