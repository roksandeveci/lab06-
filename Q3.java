
import java.util.Random;
public class Q3 {
    public static void main(String[] args) {
        Random r = new Random(System.currentTimeMillis());
        String[] weather = new String[1000000];
        for (int i = 0;i<400000;i++) weather[i] = "Sunny";
        for (int i =400000; i < 700000;i++) weather[i] ="Cloudy";
        for (int i =700000 ; i<900000;i++) weather[i]="Rainy";
        for (int i = 900000; i<1000000;i++) weather[i]="Stormy";
        int totalSunny = 0;
        int totalCloudy = 0;
        int totalRainy = 0;
        int totalStormy = 0;
        for (int i =0;i<1000000;i++) {
            int randomNumber = r.nextInt(1000000);
            switch(weather[randomNumber] ){
                case "Sunny":
                    totalSunny++;
                    break;
                case "Cloudy":
                    totalCloudy++;
                    break;
                case "Rainy":
                    totalRainy++;
                    break;
                case "Stormy":
                    totalStormy++;
                    break;
            }
        }System.out.println("Sunny: "+ totalSunny +" Cloudy "+ totalCloudy +" Rainy "+ totalRainy +" Stormy " + totalStormy  );
        System.out.printf("Sunny: %d (%.2f%%)\n", totalSunny, totalSunny / 10000.0);
        System.out.printf("Cloudy: %d (%.2f%%)\n", totalCloudy, totalCloudy / 10000.0);
        System.out.printf("Rainy: %d (%.2f%%)\n", totalRainy, totalRainy / 10000.0);
        System.out.printf("Stormy: %d (%.2f%%)\n", totalStormy, totalStormy / 10000.0);


    }


        }



