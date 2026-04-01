class SumNnosRecurrsion {
public static void main(String[] args){
System.out.println(sumnos_rec(4));
}
static int sumnos_rec(int num){
if(num != 0){
return num + sumnos_rec(num-1);
}else{
return num;
}
}
}