class DigitSum1{
public static void main(String[] args){
DigitSum ds=new DigitSum();
ds.findDigitSum();
}

void findDigitSum(){
int N=742,r=0,dSum=0;
while(N!=0){
r=N%10;
dSum=dSum+r;
N=N/10;
}
System.out.println(dSum);
}
}