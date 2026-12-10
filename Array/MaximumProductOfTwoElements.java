/*
Problem: Maximum Product of Two Elements in an Array

Input:
nums = [3, 4, 5, 2]

Output:
12

Explanation:
nums[1] = 4
nums[2] = 5

(4 - 1) * (5 - 1)
= 3 * 4
= 12

So, the maximum product is 12.

Approach:
1. First loop selects one element from the array.
2. Second loop selects the next element.
3. Calculate the product of both elements after subtracting 1.
4. Compare the product with max.
5. If product is greater, update max.
6. Finally, return max.

Time Complexity: O(n^2)
Space Complexity: O(1)

*/

import java.util.Scanner;
class  MaximumProductOfTwoElements{
   public int maximumProduct(int nums[]){
        int max=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                int pro=(nums[i]-1)*(nums[j]-1);
                if(pro>max){
                    max=pro;
                }
            }
        }
        return max;
   }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int nums[]=new int[n];
    for(int i=0;i<n;i++){
        nums[i]=sc.nextInt();
    }
       MaximumProductOfTwoElements obj=new MaximumProductOfTwoElements();
       int res=obj.maximumProduct(nums);
        System.out.print(res);
   }
}