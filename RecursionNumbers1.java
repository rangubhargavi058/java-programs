class RecursionNumbers1 {
public static void main(String[] args) {
printnos_rec(9);
}
static void printnos_rec(int i) {
if (i == 0) {
return;
}
printnos_rec(i - 1);
System.out.println(i);
}
}