import java.util.Random;
import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Random r = new Random(System.currentTimeMillis());
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for(int i=0;i<numbers.length;i++) {
            numbers[i] = r.nextInt(99);
            System.out.println(numbers[i]);
        }
        System.out.println("-------");
        int[] rotated = rotate(numbers);
        for(int i=0;i<rotated.length;i++) {
            System.out.println(rotated[i]);
        }
    }

    public static int[] rotate(int[] arr){
        int[] newArr = new int[arr.length];
        newArr[0] = arr[arr.length-1];
        for(int i=1;i< arr.length;i++) {
            newArr[i]=arr[i-1];
        }
        return newArr;
    }
}