import java.util.Random;

public class Q4 {
    public static void main(String[] args) {
        Random r = new Random(System.currentTimeMillis());
        int[] numbers = new int[30];
        int totalPeak = 0;
        int maxPeak = 0;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = r.nextInt(100) + 1;
        }

        System.out.print("Array: ");
        for (int n : numbers) System.out.print(n + " ");
        System.out.println();

        for (int i = 1; i < numbers.length - 1; i++) {
            if (numbers[i] > numbers[i - 1] && numbers[i] > numbers[i + 1]) {
                System.out.println("Peak value is " + numbers[i] + " because immediate neighbors are " + numbers[i - 1] + " and " + numbers[i + 1]);
                totalPeak++;
                if (numbers[i] > maxPeak) {
                    maxPeak = numbers[i];
                }
            }
        }

        System.out.println("Total number of peaks: " + totalPeak);
        System.out.println("Tallest peak value: " + maxPeak);
    }
}
