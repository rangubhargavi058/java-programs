import java.util.Scanner;
class CharEx4{
public static void main(String[] args){
CharEx4 ce = new CharEx4();
ce.CharArray();
}
void CharArray(){
Scanner scan = new Scanner(System.in);
char c='z';
int ascii=(int)c;
System.out.println("char to ASCII conversion:" +ascii);
}
static void AsciiToChar(){
int num=90;
char c =(char)num;
System.out.println("ASCII to char conversion" + c);
}
}