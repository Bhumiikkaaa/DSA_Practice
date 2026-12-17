import java.util.*;

class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n-1];
        int x=0, y=0;
        for(int i=0;i< n-1;i++){
            nums[i] = sc.nextInt();
        }
        for(int i=0;i< n-1;i++){
            x = x^nums[i];
        }
        for(int i=0; i<n;i++){
            y = y^(i+1);
        }
        System.out.print(x^y);
    }
}
