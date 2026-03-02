class DigitSum4{
public static void main(String[] args){
DigitSum4 ds = new DigitSum4();
int M = 9876;
ds.findDigitSum(M);
}
void findDigitSum(int N){
int r=0,dsum=0;
while(N!=0){
r=N%10;
dsum=dsum+r;
N=N/10;
}
System.out.println(dsum);
}
}
