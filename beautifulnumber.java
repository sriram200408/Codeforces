import java.util.*;

public class beautifulnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int z = sc.nextInt();
        for(int y=0;y<z;y++){
int l = sc.nextInt();
int r = sc.nextInt();
int ans = 0;
if((l>0 && r>0) || (l<0 && r<0)){
    ans = l-r;
    ans= (ans<0)?ans*-1:ans;
}
else if(l<0 && r>0){
l = l*-1;
if(l>r){
    ans = l-r-1;
}
else if (r>l){
    ans = r-l-1;
}
else{
    ans = 0;
}
}
else if(l==0 && r==0){
 ans = 0; 
        }
         else if(r==0){
            ans = -l-1;
        }
        else{
            ans = (r-1);
        }
        System.out.println(ans);
       
    }
}
}