import java.util.*;


public class Main{

    public static void main(String[] args){
        int[] ans = Solution.productOfArrayExceptSelf(new int[]{1,2,3,4});
        Arrays.stream(ans).forEach(System.out::println);
    }
}