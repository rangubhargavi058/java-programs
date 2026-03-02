class DigitSum6{
public static void main(String[] args){
DigitSum6 ds = new DigitSum6();
int res = ds.findDigitSum(2231472);
System.out.println(res);
}
int findDigitSum(int N){
int r=0,dsum=0;
while(N!=0){
r=N%10;
dsum=dsum+r;
N=N/10;
}
return dsum;
}
}