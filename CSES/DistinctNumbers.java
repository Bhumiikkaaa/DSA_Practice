// import java.util.*;
// public class DistinctNumbers {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] nums = new int[n];
//         for(int i=0;i<n;i++){
//             nums[i] = sc.nextInt();
//         }
//         Arrays.sort(nums);
//         int count = 1;
//         for(int i=1; i<n; i++){
//             if(nums[i]!=nums[i-1]){
//                 count++;
//             }
//         }
//         System.out.println(count);
//     }
// }

// import java.util.*;
// public class DistinctNumbers {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] nums = new int[n];
//         for(int i=0;i<n;i++){
//             nums[i] = sc.nextInt();
//         }
//         Set<Integer> s = new HashSet<>();
//         for(int i=0; i<n; i++){
//             s.add(nums[i]);
//         }
//         System.out.println(s.size());
//     }
// }

import java.util.*;
import java.io.*;
public class DistinctNumbers {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        
        int n = Integer.parseInt(br.readLine().trim());
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        Set<Integer> s = new HashSet<>();
        
        for (int i = 0; i < n; i++) {
            s.add(Integer.parseInt(st.nextToken()));
        }
        System.out.println(s.size());
    }
}
