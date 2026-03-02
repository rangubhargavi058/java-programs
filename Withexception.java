public class Withexception {
public static void main(String[] args) {
int n = 10;
int m = 0;
try {
int ans = n / m;
System.out.println("Answer is: "+ans);
}
catch(ArithmeticException e){
System.out.println("Zero Division Error...!");
}
}
}
