class RecursionNumbers {
public static void main(String [] args){
printnos_rec(9);
}
static void printnos_rec(long i){
if(i<0){
return;
}
System.out.println(i);
printnos_rec(i-1);
}
}