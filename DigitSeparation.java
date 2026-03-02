import java.util.Scanner;
class DigitSeparation  {
public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
int num = sc.nextInt(); 
while(num > 0) 
int digit = num % 10;
System.out.println(digit);
num = num / 10;
}
}
}