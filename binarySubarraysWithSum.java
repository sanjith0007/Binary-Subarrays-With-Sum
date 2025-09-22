
import java.util.Scanner;

public class binarySubarraysWithSum {
    public static void main(String[] args) {
        Scanner jk=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=jk.nextInt();
        System.out.print("Enter the numbers: ");
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=jk.nextInt();
        }
        System.out.print("Enter the goal value: ");
        int goal=jk.nextInt();
        int l=0;
        int cnt=0;
        while(l<nums.length){
            int sum=0;
            int r=l;
            while(r<nums.length){
                sum+=nums[r];
                if(sum==goal){
                    cnt++;
                }
                r++;
            }
            l++;
        }
        System.out.println("The number of subarrays are: "+cnt);
    }
}
