import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        int[] studentIDs = new int[20];
        for (int i = 0; i < studentIDs.length; i++) {
            studentIDs[i] = i+1000;
        }Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] largerStudentIDs = new int[n];
        for(int i=0;i<studentIDs.length;i++) {
            largerStudentIDs[i] = studentIDs[i];
        }for(int i=0;i<largerStudentIDs.length;i++) {
            System.out.println(  "larger is [" + i + "] = " + largerStudentIDs[i]);
        }
    }
}
