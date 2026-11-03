package Number;
import java.util.Scanner;
public class ReverseInteger {
    public int reverse(int x) {
        int r=0;
        while(x!=0){
            int d=x%10;
            x=x/10;
            if(r>214748364||(r==214748364&&d>7)){
                return 0;
            }
            if(r<-214748364||(r==-214748364&&d<-8)){
                return 0;
            }
            r=r*10+d;
        }
        return r;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ReverseInteger obj=new ReverseInteger();
        int result=obj.reverse(n);
        System.out.println(result);
    }
}