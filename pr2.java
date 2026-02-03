
import java.util.Scanner;
public class pr2{
    public static int sum(int n) {
        int sum =0;

        for(int i=0;i<=n;i++){
            if(i%2 != 0){
                 sum = sum+i;
            }
    } 
    return sum;
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("eneter the number");
    int n = sc.nextInt();

    int result = sum(n);
    System.out.println(result);
}
}