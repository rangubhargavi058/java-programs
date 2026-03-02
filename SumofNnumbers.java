import java.util.Scanner;
class SumOfNnumbers{
public static void main(String[] args){
Scanner scan=new Scanner(System.in);
System.out.println("Enter a value for n");
int n=scan.nextInt();
int Sum=0;
for(int i=1;i<=n;i++){
Sum=Sum+i;
}
System.out.println(Sum);
}
}
