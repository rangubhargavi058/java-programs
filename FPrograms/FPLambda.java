public class FPLambda{
public static void main(String[] args){

Runnable r 
= () 
-> System.out.println("Runnable in Runnable thread");

r.run();
System.out.println("Running in main Thread");
}
}