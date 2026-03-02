class DigitSum5{
public static void main(String[] args){
DigitSum5 ds = new DigitSum5();
int res=ds.findDigitSum();
System.out.println(res);
}
int findDigitSum(){
int N=2231472;
int r=0,dsum=0;
while(N!=0){
r=N%10;
dsum=dsum+r;
N=N/10;
}
return dsum;
}
}