import java.util.Scanner;

class PrintNnumbers {
public static void main(String[] args) {
Scanner scan=new Scanner(System.in);
System.out.println("Enter value of N");
int N=scan.nextInt();

System.out.println("Output starts here");

for (int i=1;i<=N;i++){
System.out.println(i);
}
}
}