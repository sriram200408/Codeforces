import java.util.*;
public class six {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    int z = sc.nextInt();
    for(int y=0;y<z;y++){
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        String p = sc.next();
        String q = sc.next();
        if(n-m!=3){System.out.println("NO");
            continue;
        }
        int[] arr1 = new int[n];
        int[] arr2 = new int[m];
        for(int i=0;i<n;i++){
            arr1[i] = (int)(p.charAt(i));
        }
        for(int i=0;i<m;i++){
            arr2[i] = (int)(q.charAt(i));
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int ptr1 = 0;
        int ptr2 = 0;
        while(ptr1<arr1.length && ptr2<arr2.length){
if(arr1[ptr1] == arr2[ptr2]){
    arr1[ptr1] = 200;
    ptr1++;
    arr2[ptr2++] = 200;
        }
        else if(arr1[ptr1] < arr2[ptr2]){
            ptr1++;
        }
        else{
            ptr2++;
        }
        }
        Arrays.sort(arr1);
        if(arr1[0] == 105 && arr1[1] == 115 && arr1[2] == 120 && arr1[3] == 200) System.out.println("YES");
        else System.out.println("NO");

    }
  }
}
