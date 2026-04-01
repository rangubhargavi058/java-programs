import java.util.Scanner;
class RecursionNumbers2 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number: ");
long n = sc.nextLong();
n=Math.abs(n);
printnos_rec(n);
}
static void printnos_rec(long i) {
if (i <= 0) {
return;
}
System.out.println(i);
printnos_rec(i - 1);
}
}