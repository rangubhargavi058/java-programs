import java.util.Scanner;
class  CharArray{
public static void main(String[] args){
char[] arr=new char[]{'A','B','C'};
char X='A';
int flag = 0;
for(int i=0;i<arr.length;i++){
if(arr[i]==X){
System.out.println(X + "found");
flag=1;
break;
}
}
if(flag==0){
System.out.println("Not found");
}
}
}
