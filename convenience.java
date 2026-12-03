import java.util.*;
public class convenience{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int z = sc.nextInt();
        Stack<Integer> st = new Stack<>();
        Stack<Integer> ans = new Stack<>();
        for(int o=0;o<z;o++){
            int n = sc.nextInt();

            String str = sc.next();
            for(int i=0;i<n;i++){
if(str.charAt(i) == '1'){
    st.push(i+1);
}
else if( str.charAt(i)=='2'){
    if(!st.isEmpty()){
        st.pop();
        ans.push(i+1);
    }
}

            }
          
            while(!st.isEmpty()){
                ans.push(st.pop());
            }
            int count = ans.size();
            System.out.println( count);
           int[] arr = new int[count];
           for(int i=0;i<count;i++){
            arr[i] = ans.pop();
           }
           Arrays.sort(arr);
           for(int i=0;i<count;i++){
            System.out.print(arr[i] + " ");
           }
            
            
            System.out.println();
            st.clear();
            ans.clear();
        }
    }
}