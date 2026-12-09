/*
Problem: Find Numbers with Even Number of Digits

Input:
nums = [12, 345, 2, 6, 7896]

Output:
2

Explanation:
12 has 2 digits (Even)
345 has 3 digits (Odd)
2 has 1 digit (Odd)
6 has 1 digit (Odd)
7896 has 4 digits (Even)

So, there are 2 numbers with even number of digits.

Approach:
1. First loop selects each number from the array.
2. Initialize count = 0 for every number.
3. Use while loop to count the digits.
4. Use n % 10 to get the last digit.
5. Use n / 10 to remove the last digit.
6. Check whether count is divisible by 2.
7. If even, increment result.
8. Finally, return result.

Time Complexity: O(n * d)
Space Complexity: O(1)

Where:
n = Number of elements in the array.
d = Maximum number of digits in an element.
*/

import java.util.*;
public class FindNumberswithEvenNumberofDigits{
    public int findNumbers(int[] nums){
        int res=0;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            int c=0;
            while(n!=0){
                int d=n%10;
                c++;
                n=n/10;
            }
            if(c%2==0){
                res++;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
          nums[i]=sc.nextInt();
        }
        FindNumberswithEvenNumberofDigits obj=new FindNumberswithEvenNumberofDigits();
        int res=obj.findNumbers(nums);
        System.out.print(res);
    }
}