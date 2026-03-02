public class FLPLambda{
public static void main(String[] args){
Runnable r
=()
-> System.out.println("Running in Runnable thread");
r.run();
System.out.println("Running in Main thread");
}
}
