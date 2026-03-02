class UpperToLower1{
public static void main(String[] args){
String str = "Amma";
int i=0;
while(i<str.length()){
int asci=str.charAt(i);
if(asci>=65&&asci<=90){
asci=asci+32;
}
System.out.println((char)asci);
i++;
}
}
}
