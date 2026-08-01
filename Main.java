import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a size of the array: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Max contiguous sum is: " + maxSubArraySum(a));
    }
    static int maxSubArraySum(int a[]) {
        int size = a.length;
        int max_so_far = Integer.MIN_VALUE, max_ending_here = 0;
        for(int i=0;1<size;i++){
            max_ending_here = max_ending_here+a[1];

            if (max_so_far<max_ending_here){
                max_so_far=max_ending_here;
            }
            if (max_ending_here<0){
                max_ending_here=0;
            }
        }
        return max_so_far;
    }
}