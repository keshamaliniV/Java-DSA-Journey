package Number;
/*
Problem: Palindrome Number (LeetCode 9)

Input:
121

Output:
true

Explanation:
1. If the number is negative, return false.
2. Store the original number in a variable a.
3. Initialize r=0 to store the reversed number.
4. Extract the last digit using x%10.
5. Add the digit using r=r*10+x%10.
6. Remove the last digit using x=x/10.
7. Repeat until x becomes 0.
8. Compare the reversed number with the original number.
9. If both are equal, return true; otherwise, return false.

Time Complexity: O(log10 n)
Space Complexity: O(1)
*/

import java.util.Scanner;
public class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int a=x;
        int r=0;
        while(x!=0){
            r=r*10+x%10;
            x=x/10;
        }
        return r==a;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        PalindromeNumber obj=new PalindromeNumber();
        boolean result=obj.isPalindrome(n);
        System.out.println(result);
        sc.close();
    }
}