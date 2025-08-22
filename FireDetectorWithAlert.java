import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;

class FireDetector{
    private int temperature;
    private int smokeLevel;

    public FireDetector(int temperature, int smokeLevel){
               this.temperature = temperature;
               this.smokeLevel = smokeLevel;
    }

    public String detectFire(){
        if (temperature > 60 && smokeLevel > 70) {
            return "🚨 Fire Detected! Active Alarm & Sprinklers.";
        }else if (temperature > 60 || smokeLevel > 70) {
            return "⚠ Warning: Possible Fire Risk.";
        } else {
            return "✅ Environment Safe.";
        }
    }
}

public class FireDetectorWithAlert{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter temperature (°C)");
            int temp = sc.nextInt();
            System.out.println("Enter smoke level (0-100):");
            int smoke = sc.nextInt();

            //Create detector object
            FireDetector detector = new FireDetector(temp, smoke);
            String detectFire = detector.detectFire();

            System.out.println(detectFire);

            saveLogs(temp, smoke, detectFire);
        } catch (Exception e) {
            System.out.println("❌ Invalid input! Please enter numbers only.");
        } finally {
            sc.close();
        }
    }

    private static void saveLogs(int temp, int smoke , String result){
         try(FileWriter writer = new FileWriter("fire_logs.txt", true)) {
             writer.write(LocalDateTime.now() + " | Temp: " + temp + "°C | Smoke: " + smoke + " | Result: " + result + "\n");
             System.out.println("📁 Logs saved in fire_logs.txt");
         } catch (IOException  e) {
            System.out.println("❌ Error saving logs: " + e.getMessage());
         }
    }
}