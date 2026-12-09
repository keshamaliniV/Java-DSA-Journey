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