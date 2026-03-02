import java.util.Arrays;

public class SumAbsoluteDifferences{
public int[] getSumAbsoluteDifferences(int[] nums) {
int n = nums.length;
int[] ans = new int[n];
long totalSum = 0;
for (int num : nums) {
totalSum += num;
}
long leftSum = 0;
for (int i = 0; i < n; i++) {
long rightSum = totalSum - leftSum - nums[i];
long leftPart = (long) nums[i] * i - leftSum;
long rightPart = rightSum - (long) nums[i] * (n - i - 1);
ans[i] = (int) (leftPart + rightPart);
leftSum += nums[i];
}
 return ans;
}
public static void main(String[] args) {
SumAbsoluteDifferences sol = new SumAbsoluteDifferences();
int[] nums = {1, 4, 6, 8, 10};
int[] result = sol.getSumAbsoluteDifferences(nums);
System.out.println(Arrays.toString(result));
}
}