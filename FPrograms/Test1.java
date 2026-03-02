class Test1{
public static void main (String[] args){
Runnable r = new Runnable(){
public void run(){
System.out.println("Runnable class");
}
};
r.run();
System.out.println("Running from method");
}
}