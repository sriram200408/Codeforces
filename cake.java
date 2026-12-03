import java.util.*;

public class cake {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int z = sc.nextInt();   
        for (int y = 0; y < z; y++) {
            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            
            int[] arr = new int[l];
            
            // 1. Mark all remainders visited by multiples of 'a'
            int a1 = a % l;
            int mult = 2;
            while (arr[a1] == 0) {
                arr[a1] = 1;
                a1 = (int)((1L * a * mult) % l);
                mult++;
            }
            
            // 2. Mark all remainders visited by multiples of 'b' (reset mult!)
            int b1 = b % l;
            mult = 2;
            while (arr[b1] < 2) {
                arr[b1] += 2; // Adds 2: becomes 2 if only 'b' visited, 3 if BOTH visited
                b1 = (int)((1L * b * mult) % l);
                mult++;
            }
            
            // 3. Count positions visited by both (where arr[i] == 3)
            int ans = 0;
            for (int i = 0; i < l; i++) {
                if (arr[i] == 3) ans++;
            }
            System.out.println(ans);
        }
    }
}