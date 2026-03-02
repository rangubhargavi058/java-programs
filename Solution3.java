class Solution3 {
public void sortColors(int[] nums) {
int start = 0, mid = 0, end = nums.length - 1;
while (mid <= end) {
switch (nums[mid]) {
case 0:
swap(nums, start++, mid++);
break;
case 1:
mid++;
break;
case 2:
swap(nums, mid, end--);
break;
}
}
}
void swap(int[] nums, int i, int j) {
int temp = nums[i];
nums[i] = nums[j];
nums[j] = temp;
}
public static void main(String[] args) {
int[] nums = {2, 0, 2, 1, 1, 0};
Solution3 obj = new Solution3();
obj.sortColors(nums);
System.out.println("Sorted Array:");
for (int num : nums) {
System.out.print(num + " ");
}
}
}