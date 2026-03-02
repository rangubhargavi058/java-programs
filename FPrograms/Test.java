class Runnable{
public void run(){
System.out.println("Running class");
}
}
class Test{
public static void main(String[] args){
Runnable r= new Runnable();
r.run();
System.out.println("Main Class");
}
}