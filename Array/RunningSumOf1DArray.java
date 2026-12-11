/*
Problem: Running Sum of 1D Array

LeetCode Problem Number: 1480

Sample Input:
nums = [1, 2, 3, 4]

Sample Output:
[1, 3, 6, 10]

Explanation:
The running sum is calculated by adding the current
element with all the previous elements.

Index 0: 1
Index 1: 1 + 2 = 3
Index 2: 1 + 2 + 3 = 6
Index 3: 1 + 2 + 3 + 4 = 10

Approach:
1. Start the loop from index 1.
2. Add the previous running sum to the current element.
3. Update the current array element.
4. Return the modified array.

Time Complexity: O(n)
- We traverse the array only once.

Space Complexity: O(1)
- We modify the original array without using extra space.
*/

import java.util.*;
class RunningSumOf1DArray{
   public int[] runningSum(int[] nums){
    for(int i=1;i<nums.length;i++){
        nums[i]=nums[i]+nums[i-1];
    }
    return nums;
   }
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int nums[]=new int[n];
       for(int i=0;i<n;i++){
        nums[i]=sc.nextInt();
       }
       RunningSumOf1DArray obj=new RunningSumOf1DArray();
       int[] res=obj.runningSum(nums);
       for(int i=0;i<nums.length;i++){
         System.out.print(res[i]+" ");
       }
   }
}
