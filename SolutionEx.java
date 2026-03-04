class SolutionEX{
public void MoveZeroes(int[] nums){
int j=0;
for(int i=0;i<nums.length;i++){
if(num[i]!=0){
nums[i]=nums[j];
j++;
}
}
while(j<nums.length){
nums[j]=0;
j++;
}
}
}
